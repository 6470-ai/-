<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>设备预约系统 - 设备列表</title>
  <style>
    body { font-family: "Microsoft YaHei", sans-serif; background: #f4f7fb; margin: 0; padding: 24px 40px; }
    h2 { color: #1f4e79; font-size: 20px; margin: 0 0 6px; }
    .bar { margin: 14px 0; font-size: 13px; color: #555; }
    .bar a { color: #2069b4; text-decoration: none; margin-right: 16px; }
    table { width: 100%; border-collapse: collapse; background: #fff; font-size: 13px; }
    th, td { border: 1px solid #e2e8f0; padding: 8px 10px; text-align: left; }
    th { background: #eef4fb; color: #1f4e79; font-weight: 600; }
    .st0 { color: #1e8449; }
    .st1 { color: #b9770e; }
    .empty { text-align: center; color: #999; }
  </style>
</head>
<body>
<h2>设备列表</h2>
<div class="bar">
  当前用户：<b><%= session.getAttribute("user") %></b>
  &nbsp;|&nbsp; 记录数：<b><c:out value="${fn:length(devices)}" default="0"/></b>
  <a href="<%= request.getContextPath() %>/device/form">＋ 新增设备</a>
  <a href="<%= request.getContextPath() %>/logout">退出登录</a>
</div>
<table>
  <tr>
    <th style="width:60px">ID</th>
    <th>设备名称</th>
    <th>所属部门</th>
    <th>责任人</th>
    <th style="width:90px">状态</th>
    <th style="width:160px">创建时间</th>
    <th style="width:70px">操作</th>
  </tr>
  <c:forEach var="d" items="${devices}">
    <tr>
      <td>${d.id}</td>
      <td><c:out value="${d.name}"/></td>
      <td><c:out value="${d.dept}"/></td>
      <td><c:out value="${d.owner}"/></td>
      <td>
        <c:choose>
          <c:when test="${d.status == 0}"><span class="st0">可预约</span></c:when>
          <c:otherwise><span class="st1">已预约</span></c:otherwise>
        </c:choose>
      </td>
      <td>${d.createTime}</td>
      <td><a href="<%= request.getContextPath() %>/device/delete?id=${d.id}">删除</a></td>
    </tr>
  </c:forEach>
  <c:if test="${empty devices}">
    <tr><td colspan="7" class="empty">暂无设备记录</td></tr>
  </c:if>
</table>
</body>
</html>
