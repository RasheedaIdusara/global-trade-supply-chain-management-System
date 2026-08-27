package lk.globaltrade.interceptor;

import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.servlet.http.HttpServletRequest;
import lk.globaltrade.annotation.Audited;
import lk.globaltrade.context.AuditContext;
import lk.globaltrade.entity.AuditLog;
import lk.globaltrade.enums.AuditStatus;
import lk.globaltrade.service.AuditLogService;
import lk.globaltrade.util.JwtUtil;

@Interceptor
@Audited
@Priority(Interceptor.Priority.APPLICATION + 1)
public class AuditLogInterceptor {

    @Inject
    private AuditLogService auditLogService;

    @Inject
    private AuditContext  auditContext;

    @Inject
    private HttpServletRequest request;

    @AroundInvoke
    public Object log(InvocationContext context) throws Exception {

        String email = "UNKNOWN";
        String role = "UNKNOWN";

        AuditStatus status = AuditStatus.FAILED;

        try {

            String token = null;

            if (request.getCookies() != null) {

                for (jakarta.servlet.http.Cookie cookie : request.getCookies()) {

                    if ("ACCESS_TOKEN".equals(cookie.getName())) {
                        token = cookie.getValue();
                        break;
                    }
                }
            }

            if (token != null && JwtUtil.isValid(token)) {

                DecodedJWT jwt =
                        JwtUtil.parseToken(token);

                email = jwt.getSubject();

                java.util.List<String> roles =
                        jwt.getClaim("roles")
                                .asList(String.class);

                if (roles != null && !roles.isEmpty()) {
                    role = roles.get(0);
                }
            }

            System.out.println(
                    ">>> AUDIT INTERCEPTOR CALLED: " +
                            context.getMethod().getName()
            );

            Object result =
                    context.proceed();

            status = AuditStatus.SUCCESS;

            return result;

        } catch (Exception e) {

            status = AuditStatus.FAILED;

            throw e;

        } finally {

            String action = auditContext.getAction();

            String description =
                    auditContext.getDescription();

            AuditLog auditLog =
                    new AuditLog(
                            email,
                            role,
                            action,
                            description,
                            status

                    );

            auditLogService.save(auditLog);
            auditContext.clear();

        }


    }

}
