package lk.globaltrade.dto;

public record LoginResponse(
        boolean success,
        String message,
        String role,
        String redirectUrl,
        String token
) {
}
