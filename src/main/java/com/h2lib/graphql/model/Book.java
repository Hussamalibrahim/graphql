package com.h2lib.graphql.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @ElementCollection(targetClass = BookType.class, fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "book_types", joinColumns = @JoinColumn(name = "book_id"))
    @Column(name = "type")
    private Set<BookType> types = new HashSet<>();

    public Book(String name, Set<BookType> types) {
        this.name = name;
        this.types = types;
    }
}
