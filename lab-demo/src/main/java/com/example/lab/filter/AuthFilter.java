package com.example.lab.filter;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

/** 过滤器链第 2 环：未登录访问受限资源时重定向到登录页。 */
public class AuthFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String uri = req.getRequestURI();
        System.out.println("[filter] 2 AuthFilter 进入  uri=" + uri);

        boolean open = uri.endsWith("/login") || uri.endsWith("/logout")
                || uri.endsWith("/hello") || uri.endsWith("/hello-old")
                || uri.endsWith("login.jsp");
        Object user = req.getSession().getAttribute("user");
        if (open || user != null) {
            chain.doFilter(request, response);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/login.jsp?from=" + uri);
    }

    public void init(FilterConfig cfg) { }

    public void destroy() { }
}
