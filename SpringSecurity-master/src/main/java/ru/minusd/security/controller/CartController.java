package ru.minusd.security.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.minusd.security.domain.dto.BookIdDTO;
import ru.minusd.security.domain.dto.BookQuantityDto;
import ru.minusd.security.domain.entity.CartItem;
import ru.minusd.security.domain.entity.User;
import ru.minusd.security.service.CartService;
import ru.minusd.security.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    private final UserService userService;

    @GetMapping
    public List<CartItem> getCart(HttpServletRequest httpServletRequest) {
        User user = userService.getByUsername(httpServletRequest.getUserPrincipal().getName());
        return cartService.getCartItems(user);
    }

    @PostMapping("/add")
    public void addToCart(HttpServletRequest httpServletRequest, @RequestBody BookQuantityDto bookQuantityDto) {
        User user = userService.getByUsername(httpServletRequest.getUserPrincipal().getName());
        cartService.addToCart(user, bookQuantityDto.getId(), bookQuantityDto.getQuantity());
    }

    @PostMapping("/remove")
    public void removeFromCart(HttpServletRequest httpServletRequest, @RequestBody BookIdDTO bookIdDTO) {
        User user = userService.getByUsername(httpServletRequest.getUserPrincipal().getName());
        cartService.removeFromCart(user, bookIdDTO.getId());
    }

    @PostMapping("/update")
    public void updateQuantity(HttpServletRequest httpServletRequest, @RequestBody BookQuantityDto bookQuantityDto) {
        User user = userService.getByUsername(httpServletRequest.getUserPrincipal().getName());
        cartService.updateQuantity(user, bookQuantityDto.getId(), bookQuantityDto.getQuantity());
    }

    @PostMapping("/clear")
    public void clearCart(HttpServletRequest httpServletRequest) {
        User user = userService.getByUsername(httpServletRequest.getUserPrincipal().getName());
        cartService.clearCart(user);
    }
}