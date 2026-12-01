<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>设备预约系统 - 登录</title>
  <style>
    body { font-family: "Microsoft YaHei", sans-serif; background: #f4f7fb; margin: 0; }
    .box { width: 360px; margin: 100px auto; background: #fff; padding: 28px 32px;
           border-radius: 8px; box-shadow: 0 2px 12px rgba(0,0,0,.08); }
    h2 { margin: 0 0 18px; color: #1f4e79; font-size: 20px; }
    label { display: block; margin: 12px 0 6px; color: #444; font-size: 14px; }
    input { width: 100%; padding: 8px; border: 1px solid #ccd; border-radius: 4px; box-sizing: border-box; }
    button { width: 100%; margin-top: 20px; padding: 10px; background: #2069b4; color: #fff;
             border: 0; border-radius: 4px; font-size: 15px; cursor: pointer; }
    .tip { margin-top: 12px; font-size: 13px; color: #c0392b; }
    .hint { margin-top: 12px; font-size: 12px; color: #888; }
  </style>
</head>
<body>
<div class="box">
  <h2>设备预约系统</h2>
  <%
    String from = request.getParameter("from");
    if (from != null && !from.isEmpty()) {
  %>
  <p class="tip">访问受限：请先登录后再访问 <b><%= from %></b></p>
  <% } %>
  <form action="<%= request.getContextPath() %>/login" method="post">
    <label>用户名</label>
    <input name="username" value="admin">
    <label>密码</label>
    <input name="password" type="password" value="123456">
    <button type="submit">登录</button>
  </form>
  <p class="hint">测试账号 admin / 123456</p>
</div>
</body>
</html>
