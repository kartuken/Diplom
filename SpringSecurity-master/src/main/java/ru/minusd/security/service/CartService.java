package ru.minusd.security.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import ru.minusd.security.domain.entity.Book;
import ru.minusd.security.domain.entity.Cart;
import ru.minusd.security.domain.entity.CartItem;
import ru.minusd.security.domain.entity.User;
import ru.minusd.security.repository.BookRepository;
import ru.minusd.security.repository.CartItemRepository;
import ru.minusd.security.repository.CartRepository;

import java.util.List;

@Service
@Transactional
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       BookRepository bookRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.bookRepository = bookRepository;
    }

    public Cart getCartForUser(User user) {
        return cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }

    public void addToCart(User user, Long id, int quantity) {
        Cart cart = getCartForUser(user);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        CartItem cartItem = cartItemRepository.findByCartAndBook(cart, book).
                orElseGet(() -> {
                    CartItem newItem = new CartItem();
                    newItem.setCart(cart);
                    newItem.setBook(book);
                    newItem.setQuantity(0);
                    return newItem;
                });

        cartItem.setQuantity(cartItem.getQuantity() + quantity);
        cartItemRepository.save(cartItem);
    }

    public void removeFromCart(User user, Long id) {
        Cart cart = getCartForUser(user);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id " + id));
        cartItemRepository.deleteByCartAndBook(cart, book);
    }

    public void updateQuantity(User user, Long id, int quantity) {
        Cart cart = getCartForUser(user);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));

        CartItem cartItem = cartItemRepository.findByCartAndBook(cart, book)
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));

        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);
    }

    public List<CartItem> getCartItems(User user) {
        Cart cart = getCartForUser(user);
        return cartItemRepository.findByCart(cart);
    }

    public void clearCart(User user) {
        Cart cart = getCartForUser(user);
        cartItemRepository.deleteByCart(cart);
    }
}