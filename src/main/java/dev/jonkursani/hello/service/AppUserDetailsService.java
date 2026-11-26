package dev.jonkursani.hello.service;

import dev.jonkursani.hello.domain.AppUser;
import dev.jonkursani.hello.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {
    private final AppUserRepository users;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. rreshti nga tabela, ose gabim
        AppUser user = users.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));
        // 2. AppUser → UserDetails; fjalëkalimin e krahason Spring Security
        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                // "USER" -> "ROLE_USER"
                .roles(user.getRole())
                .build();
    }
}
