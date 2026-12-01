# lab-demo — 实验一至三的练习工程

配合《JAVA EE 及高级开发》实验一至三的最小可运行工程：一个 Servlet 生命周期演示、一个设备台账 CRUD（JSP/Servlet 分层 + JDBC），以及会话与过滤器链。

## 技术栈

- Java EE 8（`javax.servlet.*`），**不使用** `jakarta.*`
- Tomcat 9（容器提供 Servlet 实现，依赖 scope 为 `provided`）
- JDK 11、Maven 3.8+
- MySQL 8（库名 `lab_demo`）
- JSTL 1.2（列表页标签）

## 目录结构

```
lab-demo/
├── pom.xml
├── sql/lab_demo.sql                 # 建库建表 + 三条种子数据
└── src/main/
    ├── java/com/example/lab/
    │   ├── HelloServlet.java        # /hello，记录 init/service/destroy
    │   ├── OldHelloServlet.java     # /hello-old，故意不带 charset，用于编码对照
    │   ├── db/DBUtil.java           # 连接获取与关闭
    │   ├── entity/Device.java
    │   ├── dao/DeviceDao.java       # PreparedStatement 增删查
    │   ├── web/DeviceListServlet.java / DeviceFormServlet.java
    │   │       DeviceAddServlet.java / DeviceDeleteServlet.java
    │   │       LoginServlet.java / LogoutServlet.java
    │   └── filter/CharsetFilter.java / AuthFilter.java
    └── webapp/
        ├── login.jsp
        └── WEB-INF/
            ├── web.xml              # 两个过滤器的显式顺序
            └── views/list.jsp、add.jsp
```

## 运行步骤

1. 建库建表：`mysql -uroot -p < sql/lab_demo.sql`
2. 改连接参数：`src/main/java/com/example/lab/db/DBUtil.java` 中的 URL、账号、密码
3. 打包：`mvn -Dmaven.compiler.plugin.version=3.11.0 clean package`
4. 部署：把 `target/lab-demo.war` 复制到 `%CATALINA_HOME%\webapps`，启动容器
5. 访问：
   - `http://localhost:8080/lab-demo/hello?name=张三` — 生命周期与中文输出
   - `http://localhost:8080/lab-demo/hello-old?name=张三` — 缺 charset 的乱码对照
   - `http://localhost:8080/lab-demo/device/list` — 未登录会被重定向到 `login.jsp`
   - `http://localhost:8080/lab-demo/login.jsp` — 测试账号 `admin / 123456`

## 演示要点

- `/device/add` 只实现 `doPost`：用 GET 直接访问会返回 405，用于说明"表单 method 缺失"的排查。
- 两个过滤器在 `web.xml` 中按 `CharsetFilter` → `AuthFilter` 顺序声明，链式执行顺序由此确定。
- 列表页用 `c:forEach` 与 `c:choose` 渲染状态，不写脚本片段，对应实验三的 JSTL 改造。
