package kh.edu.istad.restfulapi.dto;

public record UserUpdateRequest(
        String fullName,
        Boolean isActive
) {
}
