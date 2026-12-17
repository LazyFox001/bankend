package Heng.spring.banking.dto;

import lombok.Builder;
import Heng.spring.banking.entity.User;

@Builder
public record UserRequest(
        String username,
        String email,
        String password,
        String fullName,
        String phoneNumber,
        User.Role role
) { }
