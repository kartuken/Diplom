package ru.minusd.security.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.minusd.security.domain.entity.Book;
import ru.minusd.security.domain.entity.Cart;
import ru.minusd.security.domain.entity.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCart(Cart cart);
    Optional<CartItem> findByCartAndBook(Cart cart, Book book);
    void deleteByCartAndBook(Cart cart, Book book);
    void deleteByCart(Cart cart);
}