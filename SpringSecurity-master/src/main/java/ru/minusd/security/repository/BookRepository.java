package ru.minusd.security.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.minusd.security.domain.entity.Book;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByName(String name);

    @Query(value = "select book from Book book where lower(concat(book.name, ' ', " +
            "book.author, ' ', book.name, ' ', book.author, ' ', book.name)) like lower(:filter)")
    List<Book> filter(@Param("filter") String filter);
}
