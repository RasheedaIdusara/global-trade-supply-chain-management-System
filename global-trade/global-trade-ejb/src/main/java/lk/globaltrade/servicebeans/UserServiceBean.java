package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionManagement;
import jakarta.ejb.TransactionManagementType;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.annotation.Audited;
import lk.globaltrade.context.AuditContext;
import lk.globaltrade.dto.UserRegisterDTO;
import lk.globaltrade.dto.UserResponseDTO;
import lk.globaltrade.dto.UserStatsDTO;
import lk.globaltrade.entity.User;
import lk.globaltrade.entity.UserRoles;
import lk.globaltrade.enums.UserStatus;
import lk.globaltrade.service.UserService;
import lk.globaltrade.util.PasswordHasher;

import java.util.List;
import java.util.Optional;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
public class UserServiceBean implements UserService {

    @PersistenceContext
    private EntityManager em;

    @Inject
    private AuditContext  auditContext;

    @Override
    public void save(User user) {

        if (existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        em.persist(user);

    }

    @Override
    public Optional<User> findByEmail(String email) {
        return em.createQuery(
                        "SELECT u FROM User u " +
                                "JOIN FETCH u.userRoles " +
                                "WHERE u.email = :email",
                        User.class
                )
                .setParameter("email", email)
                .getResultList()
                .stream()
                .findFirst();
    }

    @Override
    public boolean existsByEmail(String email) {

        Long count = em.createQuery(
                        "SELECT COUNT(u) FROM User u WHERE u.email = :email",
                        Long.class
                )
                .setParameter("email", email)
                .getSingleResult();

        return count > 0;
    }

    @Override
    public Optional<UserRoles> findById(int id) {
        return Optional.ofNullable(
                em.find(UserRoles.class, id)
        );
    }

    @Override
    public User register(UserRegisterDTO userRegisterDTO, int userroleId) {

        //Email Checking
        if (existsByEmail(userRegisterDTO.email())){
            throw new IllegalArgumentException("Email already exists");
        }

        //find role
        UserRoles userRole = findById(userroleId)
                .orElseThrow(() -> new IllegalArgumentException("User Role not found"));

        User user = new User();
        user.setEmail(userRegisterDTO.email());
        user.setPassword(userRegisterDTO.password());
        user.setFirstName(userRegisterDTO.firstName());
        user.setLastName(userRegisterDTO.lastName());
        user.setMobilenumber(userRegisterDTO.mobileNumber());

        String hashedPassword = PasswordHasher.hash(userRegisterDTO.password());

        user.setPassword(hashedPassword);

        user.setUserRoles(userRole);

        em.persist(user);

        return user;


    }

    @Override
    public List<UserRoles> findAllRoles() {
        return em.createQuery(
                "SELECT r FROM UserRoles r ORDER BY r.id",
                UserRoles.class
        ).getResultList();
    }

    @Override
    public List<UserResponseDTO> findAllUsers() {

        return em.createQuery(
                        "SELECT u FROM User u " +
                                "JOIN FETCH u.userRoles " +
                                "ORDER BY u.id DESC",
                        User.class
                )
                .getResultList()
                .stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getEmail(),
                        user.getMobilenumber(),
                        user.getUserStatus().name(),
                        user.getUserRoles().getId(),
                        user.getUserRoles().getRole(),
                        user.getCreatedAt().toString()
                ))
                .toList();

    }

    @Override
    @Audited
    public void updateStatus(int userId, UserStatus status) {
        User user = em.find(User.class, userId);

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        UserStatus oldStatus = user.getUserStatus();

        user.setUserStatus(status);

        String description =
                "Changed user " + user.getEmail()
                        + " status from " + oldStatus
                        + " to " + status;

        auditContext.setAction("UPDATE_USER_STATUS");

        auditContext.setDescription(description);
    }

    @Override
    public UserStatsDTO getUserStats() {

        Long totalUsers = em.createQuery(
                "SELECT COUNT(u) FROM User u",
                Long.class
        ).getSingleResult();

        Long activeUsers = em.createQuery(
                        "SELECT COUNT(u) FROM User u " +
                                "WHERE u.userStatus = :status",
                        Long.class
                )
                .setParameter("status", UserStatus.ACTIVE)
                .getSingleResult();

        Long inactiveUsers = em.createQuery(
                        "SELECT COUNT(u) FROM User u " +
                                "WHERE u.userStatus = :status",
                        Long.class
                )
                .setParameter("status", UserStatus.INACTIVE)
                .getSingleResult();

        return new UserStatsDTO(
                totalUsers,
                activeUsers,
                inactiveUsers
        );

    }

    @Override
    public Optional<User> login(String email, String password) {


        Optional<User> userOptional = findByEmail(email);

        if (userOptional.isEmpty()) {
            return Optional.empty();
        }

        User user = userOptional.get();

        // Check account status
        if (user.getUserStatus() != UserStatus.ACTIVE) {
            return Optional.empty();
        }

        // Check password
        if (!PasswordHasher.verify(
                password,
                user.getPassword()
        )) {
            return Optional.empty();
        }

        return Optional.of(user);

    }


}
