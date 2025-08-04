package ru.minusd.security.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.minusd.security.domain.entity.OrderBook;

@Repository
public interface OrderBookRepository extends JpaRepository<OrderBook, Long> {
}
