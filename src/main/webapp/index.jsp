<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>充电桩预约与计费系统</title>
</head>
<body>
<h2>充电桩预约与计费系统（SSM）</h2>
<p>项目已启动成功，以下为各模块 REST 接口（返回 JSON）：</p>
<ul>
    <li>桩位：GET /pile/list、GET /pile/list?status=0、GET /pile/{id}</li>
    <li>预约：GET /reservation/list、POST /reservation（body: {"userId":1,"pileId":3,"startTime":"2026-11-04 09:00:00","endTime":"2026-11-04 10:00:00"}）</li>
    <li>订单：POST /order/create?userId=1&amp;pileId=1&amp;reservationId=1&amp;energy=30</li>
    <li>计费：GET /billing/list、GET /billing/order/{orderId}</li>
</ul>
<p>建议使用 Postman / 浏览器访问测试。数据库账号密码在 <code>src/main/resources/jdbc.properties</code> 中修改。</p>
</body>
</html>
