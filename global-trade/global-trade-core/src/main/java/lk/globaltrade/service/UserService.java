package lk.globaltrade.service;

import jakarta.ejb.Local;
import lk.globaltrade.dto.UserRegisterDTO;
import lk.globaltrade.dto.UserResponseDTO;
import lk.globaltrade.dto.UserStatsDTO;
import lk.globaltrade.entity.User;
import lk.globaltrade.entity.UserRoles;
import lk.globaltrade.enums.UserStatus;

import java.util.List;
import java.util.Optional;

@Local
public interface UserService {

    void save(User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<UserRoles> findById(int id);

    User register(UserRegisterDTO userRegisterDTO,int userroleId);

    List<UserRoles> findAllRoles();

    List<UserResponseDTO> findAllUsers();

    void updateStatus(int userId, UserStatus status);

    UserStatsDTO getUserStats();

    Optional<User> login(String email, String password);



}
