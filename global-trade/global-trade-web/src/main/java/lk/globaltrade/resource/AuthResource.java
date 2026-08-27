package lk.globaltrade.resource;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;
import lk.globaltrade.dto.LoginDTO;
import lk.globaltrade.dto.LoginResponse;
import lk.globaltrade.dto.UserRegisterDTO;
import lk.globaltrade.dto.UserStatsDTO;
import lk.globaltrade.entity.User;
import lk.globaltrade.enums.UserStatus;
import lk.globaltrade.util.JwtUtil;
import lk.globaltrade.service.UserService;

import java.util.Optional;

@DeclareRoles({
        "ADMIN",
        "SUPPLIER_COORDINATOR",
        "LOGISTICS_COORDINATOR",
        "WAREHOUSE_MANAGER",
        "CUSTOMS_AGENT"
})
@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    private UserService userService;

    @POST
    @Path("/logout")
    public Response logout() {

        NewCookie deleteCookie =
                new NewCookie.Builder("ACCESS_TOKEN")
                        .value("")
                        .path("/")
                        .httpOnly(true)
                        .secure(false)
                        .maxAge(0)
                        .build();

        return Response
                .ok()
                .entity("Logout successful")
                .cookie(deleteCookie)
                .build();
    }


    @POST
    @Path("/login")
    public Response login(LoginDTO dto) {

        Optional<User> userOptional =
                userService.login(
                        dto.email(),
                        dto.password()
                );

        if (userOptional.isEmpty()) {

            LoginResponse response =
                    new LoginResponse(
                            false,
                            "Invalid email or password",
                            null,
                            null,
                            null
                    );

            return Response
                    .status(Response.Status.UNAUTHORIZED)
                    .entity(response)
                    .build();
        }

        User user = userOptional.get();

        String role =
                user.getUserRoles().getRole();

        String token = JwtUtil.generateToken(user.getEmail(), role);

        String redirectUrl;

        switch (role) {

            case "ADMIN":
                redirectUrl = "pages/admindashboard.jsp";
                break;

            case "SUPPLIER_COORDINATOR":
                redirectUrl = "pages/supplier-dashboard.jsp";
                break;

            case "LOGISTICS_COORDINATOR":
                redirectUrl = "pages/logistics-dashboard.jsp";
                break;

            case "WAREHOUSE_MANAGER":
                redirectUrl = "pages/warehouse-dashboard.jsp";
                break;

            case "CUSTOMS_AGENT":
                redirectUrl = "pages/customs-dashboard.jsp";
                break;

            default:
                return Response
                        .status(Response.Status.FORBIDDEN)
                        .entity(
                                new LoginResponse(
                                        false,
                                        "No dashboard assigned for this role",
                                        role,
                                        null,
                                        null
                                )
                        )
                        .build();
        }

        NewCookie jwtCookie =
                new NewCookie.Builder("ACCESS_TOKEN")
                        .value(token)
                        .path("/")
                        .httpOnly(true)
                        .secure(false)
                        .maxAge(15 * 60)
                        .build();

        LoginResponse response =
                new LoginResponse(
                        true,
                        "Login successful",
                        role,
                        redirectUrl,
                        token
                );

        return Response
                .ok(response)
                .cookie(jwtCookie)
                .build();
    }


    @GET
    @Path("/users/stats")
    @RolesAllowed("ADMIN")
    public Response getUserStats() {

        try {

            UserStatsDTO stats =
                    userService.getUserStats();

            return Response
                    .ok(stats)
                    .build();

        } catch (Exception e) {

            return Response
                    .status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Failed to load user statistics")
                    .build();
        }
    }

    @PUT
    @Path("/users/{id}/status")
    @RolesAllowed("ADMIN")
    public Response updateUserStatus(
            @PathParam("id") int userId,
            @QueryParam("status") String status) {

        try {

            UserStatus userStatus =
                    UserStatus.valueOf(status.toUpperCase());

            userService.updateStatus(userId, userStatus);

            return Response
                    .ok()
                    .entity("User status updated successfully")
                    .build();

        } catch (IllegalArgumentException e) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
    }

    @Path("/users")
    @GET
    @RolesAllowed("ADMIN")
    public Response getAllUsers() {

        return Response
                .ok(userService.findAllUsers())
                .build();
    }

    @Path("/roles")
    @GET
    @RolesAllowed("ADMIN")
    public Response getRoles() {

        return Response
                .ok(userService.findAllRoles())
                .build();
    }

    @Path("/register")
    @POST
    @RolesAllowed("ADMIN")
    public Response registerUser(UserRegisterDTO dto) {

        try {

            User user = userService.register(dto, dto.roleId());

            return Response
                    .status(Response.Status.CREATED)
                    .entity("User registered successfully")
                    .build();

        } catch (IllegalArgumentException e) {

            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
    }


}
