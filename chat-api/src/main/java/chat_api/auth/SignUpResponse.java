package chat_api.auth;

import java.time.Instant;
import java.util.UUID;

import chat_api.user.AppUser;

public record SignUpResponse(
        UUID id,
        String email,
        String nickName,
        Instant createdAt) {

    public static SignUpResponse from(AppUser user) {
        return new SignUpResponse(
                user.getId(),
                user.getEmail(),
                user.getNickName(),
                user.getCreatedAt());
    }
}