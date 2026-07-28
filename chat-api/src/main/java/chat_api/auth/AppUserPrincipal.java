package chat_api.auth;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import chat_api.user.AppUser;

public class AppUserPrincipal implements UserDetails{

    private final UUID id;
    private final String email;
    private final String passwordHash;
    private final String nickName;
    private final Collection<? extends GrantedAuthority> authorities;

    private AppUserPrincipal(
        UUID id,
        String email,
        String passwordHash,
        String nickName,
        Collection<? extends GrantedAuthority> authorities
    ){
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.nickName = nickName;
        this.authorities = authorities;
    }

    public static AppUserPrincipal from(AppUser user){
        return new AppUserPrincipal(
            user.getId(),
            user.getEmail(),
            user.getPasswordHash(),
            user.getNickName(),
            List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
            )
        );
    }

    public UUID getId(){return id;}
    public String getNickName(){return nickName;}
    
    @Override
    public String getUsername(){
        return email;
    }

    @Override
    public String getPassword(){
        return passwordHash;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired(){
        return true;
    }

    @Override
    public boolean isAccountNonLocked(){
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired(){
        return true;
    }

    @Override
    public boolean isEnabled(){
        return true;
    }

}
