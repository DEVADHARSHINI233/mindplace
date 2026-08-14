package com.mindplace.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        String path = request.getRequestURI();

        // Allow static resources and public error endpoints
        if (path.startsWith("/css/") || path.startsWith("/js/") || path.startsWith("/images/") || path.equals("/error")) {
            return true;
        }

        // Allow public pages
        if (path.equals("/") || path.equals("/login") || path.equals("/register") || path.equals("/logout") || path.equals("/demo")) {
            // If user is already logged in, redirect away from login/register to dashboard
            if (session != null && session.getAttribute("user") != null) {
                if (path.equals("/login") || path.equals("/register")) {
                    response.sendRedirect("/dashboard");
                    return false;
                }
            }
            return true;
        }

        // For all other routes, require session validation
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("/login?error=Please log in to access this page.");
            return false;
        }

        return true;
    }
}
