package dev.jonkursani.hello.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity // JPA
@Getter // Lombok
@Setter // Lombok
@NoArgsConstructor // Lombok - konstruktori pa parametra
public class Quote {
    @Id // JPA - primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // JPA - auto increment
    private Long id;

    @NotBlank(message = "Quote is required")
    @Size(min = 5, max = 300, message = "Quote: {min} to {max} character") // perdoret per tekst
    // constraints ne kolonen e tabeles
    // nullable = false => NOT NULL
    // length => varchar(300)
    @Column(nullable = false, length = 300)
    private String text;

    // nullable = true, length = 255
//    @NotBlank(message = "Author is required")
//    private String author;
    @ManyToOne
    @NotNull(message = "Author is required")
    private Author author; // foreign key => author_id

    // validimi i vitit tani eshte te QuoteRequest (@NotFutureYear)
    private Integer year;

    // shume thenie <-> shume tag-e => tabela quote_tags
    @ManyToMany
    private Set<Tag> tags = new HashSet<>();

    LocalDateTime createdAt;

    private String createdBy;

    //    @NoArgsConstructor
//    public Quote() {}
}