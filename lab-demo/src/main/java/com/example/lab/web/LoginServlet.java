package com.example.lab.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "login", urlPatterns = "/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String user = req.getParameter("username");
        String pass = req.getParameter("password");
        if ("admin".equals(user) && "123456".equals(pass)) {
            req.getSession().setAttribute("user", user);
            resp.sendRedirect(req.getContextPath() + "/device/list");
        } else {
            resp.setContentType("text/html;charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.println("<p style=\"color:#c00\">用户名或密码错误，3 秒后返回登录页</p>");
            out.println("<meta http-equiv=\"refresh\" content=\"3;url="
                    + req.getContextPath() + "/login\">");
        }
    }
}
