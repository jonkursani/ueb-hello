package dev.jonkursani.hello.service;

import dev.jonkursani.hello.domain.AppUser;
import dev.jonkursani.hello.dto.RegisterRequest;
import dev.jonkursani.hello.repository.AppUserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final AppUserRepository users;
    private final PasswordEncoder encoder;

    public boolean isTaken(String username) {
        return users.existsByUsername(username);
    }

    @Transactional
    public void register(RegisterRequest request) {
        // 1. entitet i ri nga DTO
        var user = new AppUser();
        user.setUsername(request.username());
        // 2. fjalëkalimi kodohet këtu, një herë, para save
        user.setPassword(encoder.encode(request.password()));
        // 3. kush regjistrohet vetë është USER
        user.setRole("USER");
        users.save(user);
    }
}
