<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>新增设备</title>
  <style>
    body { font-family: "Microsoft YaHei", sans-serif; background: #f4f7fb; margin: 0; padding: 24px 40px; }
    h2 { color: #1f4e79; font-size: 20px; margin: 0 0 16px; }
    .box { width: 460px; background: #fff; padding: 22px 26px; border-radius: 8px;
           box-shadow: 0 2px 10px rgba(0,0,0,.06); }
    label { display: block; margin: 12px 0 6px; font-size: 14px; color: #444; }
    input, select { width: 100%; padding: 8px; border: 1px solid #ccd; border-radius: 4px; box-sizing: border-box; }
    button { margin-top: 18px; padding: 9px 20px; background: #2069b4; color: #fff; border: 0;
             border-radius: 4px; cursor: pointer; }
    a { margin-left: 14px; font-size: 13px; color: #666; }
  </style>
</head>
<body>
<h2>新增设备</h2>
<div class="box">
  <form action="<%= request.getContextPath() %>/device/add" method="post">
    <label>设备名称</label>
    <input name="name" placeholder="如：示波器 DSO-01">
    <label>所属部门</label>
    <input name="dept" placeholder="如：电子实验室">
    <label>责任人</label>
    <input name="owner" placeholder="如：张三">
    <button type="submit">提交</button>
    <a href="<%= request.getContextPath() %>/device/list">返回列表</a>
  </form>
</div>
</body>
</html>
