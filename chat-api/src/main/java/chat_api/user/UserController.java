package chat_api.user;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import chat_api.auth.AppUserPrincipal;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/me")
    public MeResponse me(
        @AuthenticationPrincipal AppUserPrincipal principal
    ){
        return MeResponse.from(principal);
    }
    
}
