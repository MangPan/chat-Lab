package chat_api.auth;

import java.util.Locale;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import chat_api.user.AppUser;
import chat_api.user.AppUserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public SignUpResponse signUp(SignUpRequest request){
        String normalizedEmail = request.email()
            .strip()
            .toLowerCase(Locale.ROOT);

        if(appUserRepository.existsByEmailIgnoreCase(normalizedEmail)){
            throw new EmailAlreadyExistsException();
        }

        String passwordHash = passwordEncoder.encode(request.password());

        AppUser user = new AppUser(normalizedEmail, passwordHash, request.nickName().strip());

        AppUser savedUser = appUserRepository.save(user);

        return SignUpResponse.from(savedUser);
    }


    public Authentication login(LoginRequest request){
        String normalizedEmail = request.email()
            .strip().toLowerCase(Locale.ROOT);

        var authenticationToken = UsernamePasswordAuthenticationToken.unauthenticated(
            normalizedEmail, 
            request.password()
        );

        return authenticationManager.authenticate(authenticationToken);
    }
    
}
