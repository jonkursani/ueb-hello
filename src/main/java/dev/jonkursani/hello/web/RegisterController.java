package dev.jonkursani.hello.web;

import dev.jonkursani.hello.dto.RegisterRequest;
import dev.jonkursani.hello.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class RegisterController {
    private final UserService service;

    @GetMapping("/register")
    public String form(Model model) {
        // 1. forma nis bosh
        model.addAttribute("user", new RegisterRequest("", ""));
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") RegisterRequest user,
                           BindingResult result) {
        // 1. sfida 1: emri i zënë → gabim te fusha, jo 500
        if (service.isTaken(user.username())) {
            result.rejectValue("username", "taken", "Ky emër është i zënë");
        }
        if (result.hasErrors()) {
            return "register";
        }
        service.register(user);
        // 2. sfida 2: te login-i, me mesazh
        return "redirect:/login?registered";
    }
}
