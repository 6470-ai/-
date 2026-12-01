# 部署文档（DEPLOY.md）

本文件描述如何从零把一个干净的服务器部署成可访问的「充电桩预约与计费系统」。
目标读者：没有参与开发、但具备 Linux/Windows 基本操作能力的人。

固定技术基线：**Java EE 8（`javax.*`）+ Tomcat 9 + JDK 8/11 + Maven 3.8+ + MySQL 8**。
禁止使用 Tomcat 10+、禁止引入 `jakarta.*` 依赖。

---

## 一、环境前提

| 组件 | 版本要求 | 本机验证版本 |
|---|---|---|
| 操作系统 | Linux（推荐 CentOS 7+/Ubuntu 20.04+）或 Windows 10/11 | Windows 11 |
| JDK | 8 或 11 | 11.0.31 |
| Maven | 3.8 及以上 | 3.8.8 |
| Tomcat | 9.0.x（不可用 10+） | 9.0.123 |
| MySQL | 8.0.x | 8.0.45 |
| 端口 | 8080（应用）、3306（数据库） | 8080 / 3306 |

检查命令：

```bash
java -version
mvn -v
mysql --version
```

## 二、获取代码

```bash
git clone https://github.com/6470-ai/-.git charging-pile
cd charging-pile
```

## 三、初始化数据库

1. 登录 MySQL：

```bash
mysql -uroot -p
```

2. 执行仓库内的建库脚本（会先删除同名库，再重建并写入示例数据）：

```bash
mysql -uroot -p < sql/charging_pile_db.sql
```

3. 若是已有数据的旧库升级，改用增量脚本：

```bash
mysql -uroot -p charging_pile_db < sql/upgrade_v2.sql
```

4. 确认结果：

```bash
mysql -uroot -p -e "use charging_pile_db; show tables; select count(*) from t_pile;"
```

应看到 5 张表：`t_user`、`t_pile`、`t_reservation`、`t_order`、`t_billing`。

## 四、修改数据库连接

编辑 `src/main/resources/jdbc.properties`：

```properties
jdbc.driver=com.mysql.cj.jdbc.Driver
jdbc.url=jdbc:mysql://localhost:3306/charging_pile_db?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true
jdbc.username=root
jdbc.password=你的数据库密码
```

> 生产环境建议复制 `config/jdbc.properties.example` 作为模板维护，不要提交真实密码。

## 五、构建 WAR

```bash
mvn clean package -DskipTests
```

产物：`target/charging-pile.war`（约 20 MB 以内），同时生成解包目录 `target/charging-pile/`。

## 六、启动应用

### 方式 A：Linux 云服务器直接部署

```bash
# 1. 停掉已有实例（如有）
$CATALINA_HOME/bin/shutdown.sh

# 2. 清理旧的解包目录，避免旧版本残留
rm -rf $CATALINA_HOME/webapps/charging-pile $CATALINA_HOME/webapps/charging-pile.war

# 3. 上传并部署
scp target/charging-pile.war root@服务器IP:$CATALINA_HOME/webapps/

# 4. 启动
$CATALINA_HOME/bin/startup.sh
tail -f $CATALINA_HOME/logs/catalina.out   # 看到 "Server startup in ... ms" 即启动成功
```

安全组/防火墙放行 8080：

```bash
firewall-cmd --add-port=8080/tcp --permanent && firewall-cmd --reload
```

### 方式 B：Windows 本机 Tomcat 9 部署（非 IDE）

```powershell
# 停服务
& "D:\Tomcat9\apache-tomcat-9.0.123\bin\catalina.bat" stop

# 清理旧包与旧解包目录（关键：不删目录，新 war 不会被重新展开）
Remove-Item "D:\Tomcat9\apache-tomcat-9.0.123\webapps\charging-pile.war" -Force -ErrorAction SilentlyContinue
Remove-Item "D:\Tomcat9\apache-tomcat-9.0.123\webapps\charging-pile" -Recurse -Force -ErrorAction SilentlyContinue

# 部署并启动
Copy-Item ".\target\charging-pile.war" "D:\Tomcat9\apache-tomcat-9.0.123\webapps\" -Force
& "D:\Tomcat9\apache-tomcat-9.0.123\bin\catalina.bat" start
```

### 方式 C：Docker Compose 一键启动（MySQL + Tomcat）

```bash
mvn clean package -DskipTests        # 先构建，compose 挂载的是 target/charging-pile 解包目录
docker compose up -d
docker compose logs -f tomcat
```

`docker-compose.yml` 已把 MySQL 初始化脚本挂到 `/docker-entrypoint-initdb.d`，并把
`config/docker/jdbc.properties`（数据库主机名 `mysql`）覆盖到应用内配置。

## 七、验证访问

| 检查项 | 地址 / 命令 | 期望结果 |
|---|---|---|
| 首页 | `http://服务器IP:8080/charging-pile/` | 返回管理界面 HTML |
| 桩位列表 | `http://服务器IP:8080/charging-pile/pile/list` | `{"code":200,...,"data":[...]}` |
| 统计总览 | `http://服务器IP:8080/charging-pile/stats/overview` | 含 `pileTotal`、`orderAmount` 等字段 |
| 登录 | `POST /charging-pile/user/login`，body `{"username":"zhangsan","password":"123456"}` | `code=200`，返回用户与余额 |

一键验证脚本：

```bash
bash scripts/deploy-verify.sh http://服务器IP:8080/charging-pile
```

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\deploy-verify.ps1 -BaseUrl http://localhost:8080/charging-pile
```

## 八、常见问题与故障分支

| 现象 | 可能原因 | 处理 |
|---|---|---|
| 访问 404，`catalina.out` 无应用日志 | WAR 未放入 `webapps`，或文件名与上下文路径不一致 | 确认 `webapps/charging-pile.war`，等待自动解包 |
| 端口被占用，启动报 `Address already in use: bind` | 8080 已被其他进程占用 | `netstat -ano | findstr :8080`（Windows）或 `lsof -i:8080`（Linux）定位后结束进程，或改 `conf/server.xml` 端口 |
| 页面能开但接口报 500，日志 `Communications link failure` | 数据库未启动、地址/端口错、密码错 | 用 `mysql -uroot -p` 单独验证连接，核对 `jdbc.properties` |
| 接口报 `Unknown database 'charging_pile_db'` | 未执行建库脚本 | 执行 `sql/charging_pile_db.sql` |
| 中文显示为乱码 | 数据库或连接串缺 `characterEncoding=utf8` | 确认建库使用 `utf8mb4`，连接串带 `useUnicode=true&characterEncoding=utf8` |
| 改了代码但页面没变化 | 旧解包目录未删除，Tomcat 复用了旧文件 | 删除 `webapps/charging-pile` 目录后重启 |
| 启动报 `ClassNotFoundException: javax.servlet.*` | 误用了 Tomcat 10+（`jakarta.*`） | 换回 Tomcat 9.0.x，WAR 依赖必须仍是 `javax.servlet` |
| 预约提交报日期解析失败 | JSON 日期不是 `yyyy-MM-dd HH:mm:ss` | 按该格式传参，如 `"2026-11-04 09:00:00"` |

## 九、回滚

```bash
# 保留上一版本 WAR 备份，回滚只需覆盖并重启
cp charging-pile.war.bak $CATALINA_HOME/webapps/charging-pile.war
rm -rf $CATALINA_HOME/webapps/charging-pile
$CATALINA_HOME/bin/shutdown.sh && $CATALINA_HOME/bin/startup.sh
```
