package com.shambhu.ratekeeper.service;

import com.shambhu.ratekeeper.domain.entity.AppUser;
import com.shambhu.ratekeeper.domain.entity.Role;
import com.shambhu.ratekeeper.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Set;
@Service @RequiredArgsConstructor
public class UserService {
    private final AppUserRepository userRepo;
    private final PasswordEncoder encoder;
    public void ensureDefaultAdmin(){
        if(!userRepo.existsByUsername("admin")){
            AppUser user = AppUser.builder()
                    .fullName("Admin")
                    .username("admin")
                    .password(encoder.encode("changeit"))
                    .roles(Set.of(Role.ADMIN))
                    .build();
            userRepo.save(user);
        }
    }
}