package Heng.spring.banking.dto;

import Heng.spring.banking.entity.User;

public record UserResponse(
        Long id,
        String username,
        String email,
        String fullName,
        String phoneNumber,
        User.Role role,
        boolean enabled
) {
    public static UserResponse fromUserEntity(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFullName(),
                user.getPhoneNumber(),
                user.getRole(),
                user.isEnabled()
        );
    }
}