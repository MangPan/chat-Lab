package chat_api.auth;

import java.util.UUID;

public record LoginResponse(
        UUID id,
        String email,
        String nickName) {
    public static LoginResponse from(AppUserPrincipal principal) {
        return new LoginResponse(
                principal.getId(),
                principal.getUsername(),
                principal.getNickName());
    }
}
