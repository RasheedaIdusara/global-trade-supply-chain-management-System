package lk.globaltrade.filters;

import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.globaltrade.util.JwtUtil;

import java.io.IOException;

@WebFilter("/pages/*")
public class JwtPageFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;


        String token = getTokenFromCookie(httpRequest);

        if (token == null) {

            redirectToLogin(httpRequest, httpResponse);

            return;
        }


        // ==========================================
        // 2. Validate JWT
        // ==========================================

        if (!JwtUtil.isValid(token)) {

            clearTokenCookie(httpResponse);

            redirectToLogin(httpRequest, httpResponse);

            return;
        }


        // ==========================================
        // 3. Read JWT
        // ==========================================

        DecodedJWT jwt;

        try {

            jwt = JwtUtil.parseToken(token);

        } catch (Exception e) {

            clearTokenCookie(httpResponse);

            redirectToLogin(httpRequest, httpResponse);

            return;
        }

        // ==========================================
        // 4. Get User Role
        // ==========================================

        String role = null;

        try {

            var roles =
                    jwt.getClaim("roles").asList(String.class);

            if (roles != null && !roles.isEmpty()) {
                role = roles.get(0);
            }

        } catch (Exception e) {

            httpResponse.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Invalid user role"
            );

            return;
        }

        if (role == null || role.isBlank()) {

            httpResponse.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "User role not found"
            );

            return;
        }


        // ==========================================
        // 5. Check Page Access
        // ==========================================

        String requestedPage =
                getRequestedPage(httpRequest);


        if (!hasPageAccess(role, requestedPage)) {

            httpResponse.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "You are not authorized to access this page"
            );

            return;
        }


        // ==========================================
        // 6. Continue to JSP
        // ==========================================

        chain.doFilter(request, response);
    }

    // ==================================================
    // Get JWT from Cookie
    // ==================================================

    private String getTokenFromCookie(
            HttpServletRequest request
    ) {

        Cookie[] cookies = request.getCookies();

        if (cookies == null) {
            return null;
        }

        for (Cookie cookie : cookies) {

            if ("ACCESS_TOKEN".equals(cookie.getName())) {

                return cookie.getValue();
            }
        }

        return null;
    }


    // ==================================================
    // Get Requested JSP Page
    // ==================================================

    private String getRequestedPage(
            HttpServletRequest request
    ) {

        String uri = request.getRequestURI();

        return uri.substring(
                uri.lastIndexOf("/") + 1
        );
    }


    // ==================================================
    // Role Based JSP Access
    // ==================================================

    private boolean hasPageAccess(
            String role,
            String page
    ) {

        return switch (role) {

            case "ADMIN" -> page.equals("admindashboard.jsp") || page.equals("usersmanagement.jsp") || page.equals("supplier-dashboard.jsp") || page.equals("vendor-performance.jsp") || page.equals("customs-dashboard.jsp") || page.equals("inventory-management.jsp") || page.equals("warehouse-dashboard.jsp") || page.equals("logistics-dashboard.jsp")  || page.equals("auditlogs.jsp");

            case "SUPPLIER_COORDINATOR" -> page.equals("supplier-dashboard.jsp") || page.equals("vendor-performance.jsp");

            case "LOGISTICS_COORDINATOR" -> page.equals("logistics-dashboard.jsp");

            case "WAREHOUSE_MANAGER" -> page.equals("warehouse-dashboard.jsp") || page.equals("inventory-management.jsp");

            case "CUSTOMS_AGENT" -> page.equals("customs-dashboard.jsp");

            default -> false;
        };
    }


    // ==================================================
    // Redirect to Login
    // ==================================================

    private void redirectToLogin(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.sendRedirect(
                request.getContextPath() + "/index.jsp"
        );
    }


    // ==================================================
    // Remove Invalid / Expired Cookie
    // ==================================================

    private void clearTokenCookie(
            HttpServletResponse response
    ) {

        Cookie cookie =
                new Cookie("ACCESS_TOKEN", "");

        cookie.setPath("/");
        cookie.setMaxAge(0);
        cookie.setHttpOnly(true);

        response.addCookie(cookie);
    }

}

