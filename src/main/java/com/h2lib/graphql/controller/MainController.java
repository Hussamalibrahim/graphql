package com.h2lib.graphql.controller;

import com.h2lib.graphql.model.Book;
import com.h2lib.graphql.model.BookType;
import com.h2lib.graphql.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Controller
public class MainController {

    @Autowired
    private BookService bookService;

    @QueryMapping
    public List<Book> findAll() {
        return bookService.findAll();
    }

    @QueryMapping
    public Optional<Book> findOne(@Argument Integer id) {
        return bookService.findOne(id);
    }

    @MutationMapping
    public Book save(@Argument Integer id,
                     @Argument String name,
                     @Argument Set<BookType> types) {
        return bookService.save(id, name, types);
    }

    @MutationMapping
    public boolean delete(@Argument Integer id) {
        return bookService.delete(id);
    }
}
