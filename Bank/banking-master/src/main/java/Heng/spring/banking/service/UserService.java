package Heng.spring.banking.service;

import Heng.spring.banking.dto.UserRequest;
import Heng.spring.banking.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);

    UserResponse findByUsername(String username);
}