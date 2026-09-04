package lk.globaltrade.security;

import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.AuthenticationException;
import jakarta.security.enterprise.AuthenticationStatus;
import jakarta.security.enterprise.authentication.mechanism.http.HttpAuthenticationMechanism;
import jakarta.security.enterprise.authentication.mechanism.http.HttpMessageContext;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.globaltrade.util.JwtUtil;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@ApplicationScoped
@Priority(100)
public class JWTAuthMechanism implements HttpAuthenticationMechanism {

    @Override
    public AuthenticationStatus validateRequest(
            HttpServletRequest request,
            HttpServletResponse response,
            HttpMessageContext context
    ) throws AuthenticationException {

        // ==================================================
        // 1. Get JWT
        // ==================================================

        String token = getToken(request);


        // ==================================================
        // 2. No JWT
        // ==================================================

        if (token == null || token.isBlank()) {

            if (context.isProtected()) {
                return context.responseUnauthorized();
            }

            return context.doNothing();
        }


        // ==================================================
        // 3. Validate JWT
        // ==================================================

        if (!JwtUtil.isValid(token)) {

            if (context.isProtected()) {
                return context.responseUnauthorized();
            }

            return context.doNothing();
        }


        // ==================================================
        // 4. Parse JWT
        // ==================================================

        try {

            DecodedJWT jwt =
                    JwtUtil.parseToken(token);


            // ==================================================
            // 5. Get Email
            // ==================================================

            String email =
                    jwt.getSubject();


            // ==================================================
            // 6. Get Roles
            // ==================================================

            List<String> rolesList =
                    jwt.getClaim("roles")
                            .asList(String.class);

            Set<String> roles =
                    rolesList != null
                            ? new HashSet<>(rolesList)
                            : Set.of();


            // ==================================================
            // 7. Notify Jakarta Security
            // ==================================================

            return context.notifyContainerAboutLogin(
                    email,
                    roles
            );

        } catch (Exception e) {

            e.printStackTrace();

            if (context.isProtected()) {
                return context.responseUnauthorized();
            }

            return context.doNothing();
        }
    }


    // ==================================================
    // Get JWT from Authorization Header OR Cookie
    // ==================================================

    private String getToken(HttpServletRequest request) {

        // --------------------------------------------------
        // First check Authorization header
        // --------------------------------------------------

        String authHeader =
                request.getHeader("Authorization");

        if (authHeader != null &&
                authHeader.startsWith("Bearer ")) {

            return authHeader.substring(7);
        }


        // --------------------------------------------------
        // If header not available, check Cookie
        // --------------------------------------------------

        Cookie[] cookies =
                request.getCookies();

        if (cookies != null) {

            for (Cookie cookie : cookies) {

                if ("ACCESS_TOKEN".equals(cookie.getName())) {

                    return cookie.getValue();
                }
            }
        }


        return null;
    }
}
