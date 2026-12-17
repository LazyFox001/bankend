package Heng.spring.banking.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import Heng.spring.banking.dto.UserRequest;
import Heng.spring.banking.dto.UserResponse;
import Heng.spring.banking.entity.User;
import Heng.spring.banking.repository.UserRepository;
import Heng.spring.banking.service.UserService;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // inject from Spring Security

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Username already exists");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email already exists");
        }

        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setFullName(request.fullName());
        user.setPhoneNumber(request.phoneNumber());
        user.setRole(request.role() != null ? request.role() : User.Role.CUSTOMER);

        return UserResponse.fromUserEntity(userRepository.save(user));
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::fromUserEntity)
                .toList();
    }

    @Override
    public UserResponse getUserById(Long id) {
        return UserResponse.fromUserEntity(findUserById(id));
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User existing = findUserById(id);
        existing.setUsername(request.username());
        existing.setEmail(request.email());
        existing.setFullName(request.fullName());
        existing.setPhoneNumber(request.phoneNumber());
        if (request.password() != null && !request.password().isBlank()) {
            existing.setPassword(passwordEncoder.encode(request.password()));
        }
        if (request.role() != null) {
            existing.setRole(request.role());
        }
        return UserResponse.fromUserEntity(userRepository.save(existing));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.delete(findUserById(id));
    }

    @Override
    public UserResponse findByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with username: " + username
                ));
        return UserResponse.fromUserEntity(user);
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with id: " + id
                ));
    }
}