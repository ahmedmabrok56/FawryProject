package com.example.demo.mapper;


import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ModelMapper modelMapper;

    // User Entity -> AuthResponse (for login/register)
    public AuthResponse toAuthResponse(User user, String token) {
        return new AuthResponse(token, user.getEmail(), user.getName());
    }

    // RegisterRequest -> User Entity
    public User toEntity(RegisterRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole() != null ? request.getRole() : User.Role.USER);
        return user;
    }

    // User Entity -> Map (for profile response)
    public Map<String, Object> toProfileMap(User user) {
        return Map.of(
                "id", user.getId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );
    }

    // List<User> -> List<Map>
    public List<Map<String, Object>> toListMap(List<User> users) {
        return users.stream()
                .map(this::toProfileMap)
                .collect(Collectors.toList());
    }
}