package lk.globaltrade.service;

import jakarta.ejb.Local;
import lk.globaltrade.dto.UserRegisterDTO;
import lk.globaltrade.entity.User;
import lk.globaltrade.entity.UserRoles;

import java.util.Optional;

@Local
public interface UserService {

    void save(User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<UserRoles> findById(int id);

    User register(UserRegisterDTO userRegisterDTO,int userroleId);

}
