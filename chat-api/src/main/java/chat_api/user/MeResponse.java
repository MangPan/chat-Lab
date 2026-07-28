package chat_api.user;

import java.util.UUID;

import chat_api.auth.AppUserPrincipal;

public record MeResponse(
    UUID id,
    String email,
    String nickName
) {
    public static MeResponse from(AppUserPrincipal principal){
        return new MeResponse(
            principal.getId(),
            principal.getUsername(),
            principal.getNickName()
        );
    }
    
}
