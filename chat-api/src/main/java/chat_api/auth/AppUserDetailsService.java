package chat_api.auth;

import java.util.Locale;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import chat_api.user.AppUser;
import chat_api.user.AppUserRepository;

@Service
public class AppUserDetailsService implements UserDetailsService{
    
    private final AppUserRepository appUserRepository;

    public AppUserDetailsService(AppUserRepository appUserRepository){
        this.appUserRepository = appUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email){
        String normalizedEmail = email.strip().toLowerCase(Locale.ROOT);

        AppUser user = appUserRepository
            .findByEmailIgnoreCase(normalizedEmail)
            .orElseThrow(
                () -> new UsernameNotFoundException("이메일 또는 비밀번호가 올바르지 않습니다.")
            );

        return AppUserPrincipal.from(user);
    }
    
}
