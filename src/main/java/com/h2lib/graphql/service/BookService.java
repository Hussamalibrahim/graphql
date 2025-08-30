package com.h2lib.graphql.service;

import com.h2lib.graphql.model.Book;
import com.h2lib.graphql.model.BookType;
import com.h2lib.graphql.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Optional<Book> findOne(Integer id) {
        return bookRepository.findById(id);
    }

    public Book save(Integer id, String name, Set<BookType> types) {
        Book book;
        if (id != null) {
            book = bookRepository.findById(id).orElse(new Book());
            book.setId(id);
        } else {
            book = new Book();
        }
        book.setName(name);
        book.setTypes(types);
        return bookRepository.save(book);
    }

    public boolean delete(Integer id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
