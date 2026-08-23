package lk.globaltrade.servicebeans;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionManagement;
import jakarta.ejb.TransactionManagementType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.globaltrade.dto.UserRegisterDTO;
import lk.globaltrade.entity.User;
import lk.globaltrade.entity.UserRoles;
import lk.globaltrade.service.UserService;

import java.util.Optional;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
public class UserServiceBean implements UserService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(User user) {

        if (existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        em.persist(user);

    }

    @Override
    public Optional<User> findByEmail(String email) {
        return em.createQuery("SELECT u FROM User u WHERE u.email = :email",User.class)
                .setParameter("email",email)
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
        user.setUserRoles(userRole);

        em.persist(user);

        return user;


    }
}
