package ru.minusd.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.minusd.security.domain.entity.Cart;
import ru.minusd.security.domain.entity.User;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}