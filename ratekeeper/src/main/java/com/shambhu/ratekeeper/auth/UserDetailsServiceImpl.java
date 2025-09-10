package com.shambhu.ratekeeper.auth;


import com.shambhu.ratekeeper.domain.entity.AppUser;
import com.shambhu.ratekeeper.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service

public class UserDetailsServiceImpl implements UserDetailsService {

    private final AppUserRepository userRepo;

    public UserDetailsServiceImpl(AppUserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws
            UsernameNotFoundException {
        AppUser u = userRepo.findByUsername(username).orElseThrow(() -> new
                UsernameNotFoundException("User not found"));
        var authorities = u.getRoles().stream().map(r -> new
                SimpleGrantedAuthority("ROLE_" + r.name())).collect(Collectors.toSet());
        return new
                org.springframework.security.core.userdetails.User(u.getUsername(),
                u.getPassword(), authorities);
    }
}
