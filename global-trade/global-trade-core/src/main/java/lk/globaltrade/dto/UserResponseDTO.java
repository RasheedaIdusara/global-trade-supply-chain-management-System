package lk.globaltrade.dto;

public record UserResponseDTO (
        int id,
        String firstName,
        String lastName,
        String email,
        String mobilenumber,
        String userStatus,
        int roleId,
        String role,
        String createdAt
){}

