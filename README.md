# 充电桩预约与计费系统（SSM）

基于 **Spring + SpringMVC + MyBatis** 的 Maven Web 工程，包含：**用户、桩位、预约、订单、计费、统计**六大模块，带完整 Web 管理界面。

仓库地址：<https://github.com/6470-ai/->

## 技术栈

| 层次 | 技术 | 版本 |
|---|---|---|
| 运行环境 | Java EE 8（`javax.servlet.*`）、Tomcat 9、JDK 11 | Tomcat 9.0.123 / JDK 11.0.31 |
| 构建 | Maven（`war` 打包） | 3.8.8 |
| 控制层 | Spring MVC（基于 `javax.servlet`，非 Jakarta EE 9） | 5.3.20 |
| 持久层 | MyBatis + Druid 连接池 | 3.5.11 / 1.2.15 |
| 数据库 | MySQL 8（`utf8mb4`） | 8.0.45 |
| 视图 | 原生单页 HTML + Jackson JSON | 2.13.4 |

> 本项目固定使用 Java EE 8 基线，**不含 `jakarta.*` 包、不使用 Tomcat 10+**。

## 仓库其他内容

| 目录 | 内容 |
|---|---|
| [`docs/实验报告/`](docs/实验报告/) | 课程八份实验报告（Word），含真实运行截图与命令证据 |
| [`lab-demo/`](lab-demo/) | 实验一至三的练习工程：Servlet 生命周期、JDBC 台账 CRUD、会话与过滤器链 |
| [`DEPLOY.md`](DEPLOY.md) | 三种部署方式、故障分支、回滚步骤 |
| [`CHANGELOG.md`](CHANGELOG.md) | 按八个实验推进顺序记录的改动 |

## 部署

从零部署（本机 / 云服务器 / Docker Compose 三种方式、故障分支与验证脚本）见 **[DEPLOY.md](DEPLOY.md)**。

快速自检：

```bash
bash scripts/deploy-verify.sh http://localhost:8080/charging-pile
```

## 功能清单

| 模块 | 功能 |
|------|------|
| 用户 | 注册、登录、余额查询、余额充值 |
| 桩位 | 列表（按状态筛选）、新增、状态切换（空闲/占用/故障）、删除、卡片看板 |
| 预约 | 新增预约（空闲校验 + 时间段冲突校验 + 自动占用桩位）、取消预约（释放桩位）、我的预约/全部预约 |
| 订单 | 生成订单（自动计费）、余额支付（余额不足拦截）、完成、取消、我的订单/全部订单 |
| 计费 | 计费明细（充电时长/电量/单价/服务费/合计）、按订单查询 |
| 统计 | 总览看板：桩位分布、订单数、累计收入、今日订单、待支付订单、热门桩位 Top3 |

**计费规则**：`订单金额 = 电费(充电量 × 单价) + 每单固定服务费(2.00元)`

## 目录结构

```
charging-pile/
├── pom.xml                       Maven 配置（Spring 5.3 / MyBatis 3.5 / MySQL 8）
├── sql/
│   ├── charging_pile_db.sql      建库建表（V2 全量）+ 示例数据
│   └── upgrade_v2.sql            V1→V2 升级脚本（给订单/计费加服务费字段）
└── src/main/
    ├── java/com/charging/
    │   ├── common/Result.java    统一返回封装 {code,msg,data}
    │   ├── entity/               实体：用户/桩位/预约/订单/计费
    │   ├── dao/                  MyBatis Mapper 接口
    │   ├── service/ + impl/      Service 接口与实现
    │   └── controller/           REST 控制器 + 全局异常处理
    ├── resources/
    │   ├── spring/applicationContext.xml   Spring 根容器（数据源/事务/Mapper）
    │   ├── spring/spring-mvc.xml           SpringMVC 容器
    │   ├── mapper/*.xml          SQL 映射
    │   ├── jdbc.properties       数据库连接配置
    │   └── log4j.properties
    └── webapp/
        ├── WEB-INF/web.xml       部署描述文件
        └── index.html            单页 Web 管理界面（登录后全功能操作）
```

## 在 IDEA 中运行步骤

1. **导入工程**：IDEA → `File → Open`，选择 `charging-pile` 目录，以 Maven 工程打开。
2. **建库**：执行 `sql/charging_pile_db.sql`（全新安装）或对已有库执行 `sql/upgrade_v2.sql`（升级）。
3. **改数据库密码**：修改 `src/main/resources/jdbc.properties` 中的 `jdbc.username` / `jdbc.password`。
4. **配置 Tomcat**：`Run → Edit Configurations → + → Tomcat Server → Local`，Deployment 加 `charging-pile:war exploded`。
5. **启动**：浏览器访问 `http://localhost:8080/charging-pile/`，进入 Web 管理界面。

## 接口说明（返回 JSON：`{code, msg, data}`）

| 模块 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 用户 | POST | `/user/register` | 注册 `{"username","password","phone"}` |
| 用户 | POST | `/user/login` | 登录 `{"username","password"}` |
| 用户 | PUT | `/user/{id}/recharge?amount=50` | 余额充值 |
| 用户 | GET | `/user/{id}` | 用户详情（余额） |
| 桩位 | GET | `/pile/list?status=0` | 桩位列表，status 可空（0空闲/1占用/2故障） |
| 桩位 | POST | `/pile` | 新增桩位（body JSON） |
| 桩位 | PUT | `/pile/{id}/status?status=0` | 更新状态 |
| 桩位 | DELETE | `/pile/{id}` | 删除 |
| 预约 | GET | `/reservation/list?userId=1` | 预约列表 |
| 预约 | POST | `/reservation` | 新增预约（冲突校验+占用桩位） |
| 预约 | PUT | `/reservation/{id}/cancel` | 取消预约（释放桩位） |
| 订单 | POST | `/order/create?userId=1&pileId=1&reservationId=1&energy=30` | 生成订单并计费 |
| 订单 | PUT | `/order/{id}/pay` | 支付（扣用户余额） |
| 订单 | PUT | `/order/{id}/complete` | 完成订单 |
| 订单 | PUT | `/order/{id}/cancel` | 取消订单 |
| 计费 | GET | `/billing/list`、`/billing/order/{orderId}` | 计费明细 |
| 统计 | GET | `/stats/overview` | 系统总览统计 |

> 预约 body 示例：`{"userId":1, "pileId":3, "startTime":"2026-11-04 09:00:00", "endTime":"2026-11-04 10:00:00"}`

## 状态字典

- 桩位：`0空闲` `1占用` `2故障`
- 预约：`0待使用` `1已使用` `2已取消` `3已过期`
- 订单：`0待支付` `1已支付` `2已完成` `3已取消`

## 业务闭环演示

1. 注册/登录 → 充值余额（如充 100 元）
2. 桩位看板 → 对空闲桩位发起预约（填时间段）
3. 预约成功 → 桩位变占用，可在「预约管理」取消
4. 「订单管理」生成订单（填用户、桩位、充电量）→ 自动算出 电费+服务费
5. 支付订单 → 从余额扣款；余额不足会被拦截
6. 计费明细页可看到本次充电的完整计费记录；统计页实时刷新看板

## 已验证

`mvn clean package -DskipTests` 编译打包通过，已部署到 Tomcat 并通过接口实测（登录、桩位、下单计费、支付、统计均返回正常数据）。

部署自检脚本实测结果（2026-12-01，Windows + Tomcat 9.0.123 + MySQL 8.0.45）：

```
[PASS] pile list  (http://localhost:8080/charging-pile/pile/list)
[PASS] stats      (http://localhost:8080/charging-pile/stats/overview)
[PASS] billing    (http://localhost:8080/charging-pile/billing/list)
[PASS] login api
== verification passed ==
```

## 配对部署验证

本项目已由【搭档姓名】在【操作系统 + JDK/Tomcat 版本】环境中独立部署成功
（部署时间：待补充；访问方式：http://【主机】:8080/charging-pile/）。

- 搭档仓库中的部署记录：待补充（issue / commit / 文档链接）
- 部署截图：待补充
- 搭档对 `DEPLOY.md` 的可复现性反馈：待补充

## 提交记录

| commit | 说明 |
|---|---|
| `0e39a2d` | 首次提交：SSM 工程全量源码、SQL 脚本、Web 界面、README、.gitignore（47 个文件） |

