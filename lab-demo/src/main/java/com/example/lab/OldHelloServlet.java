package com.example.lab;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

/** 修复前版本：响应未声明 UTF-8，中文按容器默认编码输出，页面显示乱码。 */
@WebServlet(name = "helloOld", urlPatterns = "/hello-old")
public class OldHelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html");
        String name = req.getParameter("name");
        if (name == null) {
            name = "访客";
        }
        PrintWriter out = resp.getWriter();
        out.println("<html><head><title>HelloServlet</title></head><body>");
        out.println("<h1>你好，" + name + "</h1>");
        out.println("<p>由 HelloServlet 处理，容器 Tomcat 9</p>");
        out.println("</body></html>");
    }
}
