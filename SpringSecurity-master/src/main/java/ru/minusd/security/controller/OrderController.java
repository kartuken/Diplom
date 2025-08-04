package ru.minusd.security.controller;


import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.minusd.security.domain.dto.AddressDto;
import ru.minusd.security.domain.dto.OrderBookWithIdDto;
import ru.minusd.security.domain.dto.OrderIdStatusDto;
import ru.minusd.security.domain.entity.CartItem;
import ru.minusd.security.domain.entity.User;
import ru.minusd.security.service.CartService;
import ru.minusd.security.service.OrderBookService;
import ru.minusd.security.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderBookService orderBookService;
    private final CartService cartService;
    private final UserService userService;

    @PostMapping("/create")
    public String createOrder(HttpServletRequest httpRequest, @RequestBody AddressDto addressDto){
        String username = httpRequest.getUserPrincipal().getName();
        User user = userService.getByUsername(username);
        List<CartItem> cartItemList = cartService.getCartItems(user);
        orderBookService.create(cartItemList, username, addressDto.getName());
        return "OK";
    }

    @GetMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public List<OrderBookWithIdDto> index(){
        return orderBookService.getALlInDto();
    }

    @PutMapping("/setOrderStatus")
    @PreAuthorize("hasRole('ADMIN')")
    public String setOrderStatus(@RequestBody OrderIdStatusDto dto){
        orderBookService.setOrderStatus(dto);
        return "OK";
    }
}
