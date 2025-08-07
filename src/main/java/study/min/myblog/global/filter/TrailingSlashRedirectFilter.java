package study.min.myblog.global.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

//@Component
public class TrailingSlashRedirectFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
        throws IOException, ServletException {

        HttpServletRequest httpReq = (HttpServletRequest) request;
        HttpServletResponse httpRes = (HttpServletResponse) response;

        String uri = httpReq.getRequestURI();
        String contextPath = httpReq.getContextPath();

        // 조건: 슬래시로 끝나고, 루트가 아니며, static 리소스가 아닌 경우
        if (uri.length() > 1 && uri.endsWith("/") &&
            !uri.contains(".") &&
            !uri.startsWith(contextPath + "/api")) {

            String redirectUri = uri.replaceAll("/+$", "");
            String queryString = httpReq.getQueryString();

            if (queryString != null) {
                redirectUri += "?" + queryString;
            }

            httpRes.setStatus(HttpServletResponse.SC_MOVED_PERMANENTLY);
            httpRes.setHeader("Location", redirectUri);
            return;
        }

        chain.doFilter(request, response);
    }
}