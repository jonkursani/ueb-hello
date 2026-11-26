package dev.jonkursani.hello.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AccessDeniedController {
    // GET, POST, PUT, DELETE => 4 metodat i menaxhon @RequestMapping
    @RequestMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
