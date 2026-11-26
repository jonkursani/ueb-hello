package dev.jonkursani.hello.web;

import dev.jonkursani.hello.dto.UserResponse;
import dev.jonkursani.hello.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

// /admin/** e mbron rregulli te SecurityConfig: asnjë rresht sigurie këtu
@Controller
@RequiredArgsConstructor
public class AdminController {
    private final AppUserRepository users;

    @GetMapping("/admin/users")
    public String users(Model model) {
        // 1. entitetet -> DTO, pa hash
        List<UserResponse> list = users.findAll().stream()
                .map(UserResponse::from)
                .toList();
        model.addAttribute("users", list);
        return "admin-users"; // templates/admin-users.html
    }
}
