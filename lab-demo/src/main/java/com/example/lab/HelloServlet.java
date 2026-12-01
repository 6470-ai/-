package com.example.lab;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "hello", urlPatterns = "/hello")
public class HelloServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {
        log("[lifecycle] init() 执行，实例创建完成");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "访客";
        }
        log("[lifecycle] service() 处理请求，参数 name=" + name);
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html><head><meta charset=\"UTF-8\">");
        out.println("<title>HelloServlet</title></head><body>");
        out.println("<h1>你好，" + name + "</h1>");
        out.println("<p>当前时间：" + new java.util.Date() + "</p>");
        out.println("<p>由 HelloServlet 处理，容器 Tomcat 9</p>");
        out.println("</body></html>");
    }

    @Override
    public void destroy() {
        log("[lifecycle] destroy() 执行，实例销毁");
    }
}
