package com.h2lib.graphql.repository;

import com.h2lib.graphql.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<  Book,Integer> {
}
