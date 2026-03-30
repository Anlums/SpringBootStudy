package org.example.newtest.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import java.io.IOException;

@WebFilter(filterName = "myFilter", urlPatterns = "/*")
public class MyFilter implements Filter {

    @Override
    public void destroy() {
    }
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        System.out.println("MyFilter.doFilter");
        System.out.println("=== Filter 拦截到请求了 ===");

        // 放行，让请求继续去 Servlet 或 Controller
        chain.doFilter(request, response);

        System.out.println("=== 请求处理完回来了 ===");
    }
    @Override
    public void init(FilterConfig config) throws ServletException {
    }
}
