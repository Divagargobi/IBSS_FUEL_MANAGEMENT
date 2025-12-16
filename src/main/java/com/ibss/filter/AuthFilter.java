package com.ibss.filter;

import com.ibss.model.User;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("*.xhtml")
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code if needed
    }

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String uri = req.getRequestURI();

        /* =======================
           ALLOW PUBLIC PAGES
           ======================= */
        if (uri.contains("login.xhtml")
                || uri.contains("javax.faces.resource")) {
            chain.doFilter(request, response);
            return;
        }

        /* =======================
           CHECK LOGIN
           ======================= */
        HttpSession session = req.getSession(false);
        User user = (session != null)
                ? (User) session.getAttribute("user")
                : null;

        if (user == null) {
            res.sendRedirect(req.getContextPath() + "/login.xhtml");
            return;
        }

        /* =======================
           ROLE-BASED SECURITY
           ADMIN ONLY PAGES
           ======================= */
        boolean adminPage =
                uri.contains("vessel")
                        || uri.contains("supplier")
                        || uri.contains("bunkering")
                        || uri.contains("voyage")
                        || uri.contains("fuelCost");

        if (adminPage && !"ADMIN".equalsIgnoreCase(user.getRole())) {
            res.sendRedirect(req.getContextPath() + "/pages/accessDenied.xhtml");
            return;
        }

        /* =======================
           ALLOW REQUEST
           ======================= */
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Cleanup code if needed
    }
}
