package com.st85230132.mystweb2;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter("/*")
public class MyFilter implements Filter {
    private String encoding;

    @Override
    public void init(FilterConfig config) throws ServletException {
        this.encoding = config.getInitParameter("encoding");
        if (this.encoding == null) {this.encoding = "UTF-8";}
        System.out.println("✅ MyFilter 已初始化，编码：" + encoding);
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        System.out.println("🔍 拦截请求: " + request.getRequestURI());
        request.setCharacterEncoding("UTF-8");

        // ⏩ 放行：交给下一个 Filter 或 Servlet
        chain.doFilter(request, response);

        // 👈 放行后：后处理
        response.setHeader("X-Filtered-By", "MyFilter");
        System.out.println("✅ 响应已返回");
    }
    @Override
    public void destroy() {
        System.out.println("❌ MyFilter 已销毁");
    }


}
