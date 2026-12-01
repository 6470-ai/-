package com.example.lab.filter;

import javax.servlet.*;
import java.io.IOException;

/** 过滤器链第 1 环：统一请求与响应编码。 */
public class CharsetFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        System.out.println("[filter] 1 CharsetFilter 进入  uri="
                + ((javax.servlet.http.HttpServletRequest) request).getRequestURI());
        chain.doFilter(request, response);
    }

    public void init(FilterConfig cfg) { }

    public void destroy() { }
}
