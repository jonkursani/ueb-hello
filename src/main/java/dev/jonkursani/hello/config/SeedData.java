package dev.jonkursani.hello.config;

import dev.jonkursani.hello.domain.AppUser;
import dev.jonkursani.hello.domain.Author;
import dev.jonkursani.hello.domain.Tag;
import dev.jonkursani.hello.repository.AppUserRepository;
import dev.jonkursani.hello.repository.AuthorRepository;
import dev.jonkursani.hello.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SeedData implements CommandLineRunner {
    private final AuthorRepository authorRepository;
    private final TagRepository tagRepository;
    private final PasswordEncoder encoder;
    private final AppUserRepository users;

    @Override
    public void run(String... args) throws Exception {
        // Seed data here
        if (authorRepository.count() == 0) {
            String[] names = {"Xhema", "Leuk", "Lorik", "Drin"};

            for (String name : names) {
                var author = new Author();
                author.setName(name);
                authorRepository.save(author);
            }
        }

        if (tagRepository.count() == 0) {
            String[] names = {"dija", "leximi", "jeta", "programimi"};

            for (String name : names) {
                var tag = new Tag();
                tag.setName(name);
                tagRepository.save(tag);
            }
        }

        // 4. përdoruesit: secili veç, nëse s'ekziston
        addUser("arta", "arta123", "USER");
        addUser("besi", "besi123", "ADMIN");
    }

    private void addUser(String username, String password, String role) {
        // kontrolli për secilin, jo për tabelën
        if (users.existsByUsername(username)) {
            return;
        }

//        var user = new AppUser();
//        user.setUsername(username);
//        // 5. në databazë shkon hash-i, jo "arta123"
//        user.setPassword(encoder.encode(password));
//        user.setRole("USER");

        // Builder
        var user = AppUser.builder()
                .username(username)
                .password(encoder.encode(password))
                // "ADMIN", jo "ROLE_ADMIN": .roles(...) e shton prefiksin
                .role(role)
                .build();

        users.save(user);
    }
}
