# CHANGELOG

按课程八个实验的推进顺序记录仓库改动，每条对应一次真实提交。

## 实验一 · 环境搭建与 Servlet 基础

- 建立 `lab-demo` 练习工程的 Maven war 骨架与 `web.xml`，依赖 `javax.servlet-api 4.0.1`（provided），不引入 Jakarta。
- 加入 `HelloServlet`：`init / service / destroy` 三处日志，用于证明容器内的生命周期顺序。
- 加入 `OldHelloServlet`：响应头只写 `text/html` 不带 charset，作为中文乱码的对照页。

## 实验二 · JSP/Servlet MVC 与 JDBC CRUD

- 加入 `DBUtil`、`Device`、`DeviceDao`：连接管理集中在工具类，SQL 只用 `PreparedStatement`，关闭动作统一在 `finally`。
- 加入设备台账的查询、表单、新增、删除四个 Servlet；`/device/add` 只实现 `doPost`，GET 访问自然得到 405。
- 加入 `sql/lab_demo.sql`：`lab_demo` 库与 `device` 表的建表脚本、三条种子数据。

## 实验三 · 会话、过滤器、JSTL 与分层重构

- 加入 `LoginServlet`、`LogoutServlet` 与 `login.jsp`：登录态写入 Session，未登录访问台账页面时重定向并带 `from` 参数。
- 加入 `CharsetFilter`、`AuthFilter`，在 `web.xml` 中显式声明顺序，形成"编码 → 鉴权"的过滤器链。
- 列表页改用 JSTL 的 `c:forEach` / `c:choose` 渲染状态，去掉脚本片段。

## 实验四至八 · 充电桩预约与计费系统

- `0e39a2d` 首次提交：SSM 全量源码、SQL 脚本、Web 界面、README、`.gitignore`。
- `6001f64` 添加 `DEPLOY.md`：三种部署方式、常见故障分支、回滚步骤。
- `8aaa243` 添加 Docker Compose（MySQL 8 + Tomcat 9）与数据库配置模板。
- `0ade37e` 添加部署后验证脚本（PowerShell / Bash 双版本），四项探针输出 PASS/FAIL 并以退出码反映结果。
- `204795c` README 增补技术栈明细、部署入口与配对部署验证小节。
- `2026-12-01` 添加 `docs/实验报告`：八份实验报告与索引说明。
