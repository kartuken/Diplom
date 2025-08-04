package ru.minusd.security.domain.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "BooksInOrder")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookInOrder {


    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Book book;

    @Column(name = "quantity")
    private Integer quantity;

}
