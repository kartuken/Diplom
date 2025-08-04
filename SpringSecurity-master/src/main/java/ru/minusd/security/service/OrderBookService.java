package ru.minusd.security.service;


import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.minusd.security.exception.InsufficientFundsException;
import ru.minusd.security.exception.QuantityException;
import ru.minusd.security.domain.dto.*;
import ru.minusd.security.domain.entity.*;
import ru.minusd.security.repository.*;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderBookService {

    private final OrderBookRepository orderBookRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final OrderStatusRepository orderStatusRepository;
    private final BookInOrderRepository bookInOrderRepository;
    private final CartService cartService;
    private final BookService bookService;

    public void create(List<CartItem> items, String username, String address){
        OrderBook order = new OrderBook();
        int totalPrice = 0;
        for(CartItem cartItem: items){
            totalPrice = totalPrice + cartItem.getQuantity() * cartItem.getBook().getPrice();
        }
        User user = userRepository.findByUsername(username).orElseThrow();
        if(user.getMoney() < totalPrice) throw new InsufficientFundsException("Not have enough money");
        user.setMoney(user.getMoney() - totalPrice);
        userRepository.save(user);
        List<BookInOrder> bookInOrderList = new ArrayList<>();
        for(CartItem cartItem: items){
            Book b = cartItem.getBook();
            if(b.getQuantity() - cartItem.getQuantity() < 0) throw  new QuantityException
                    ("quantity of item " + b.getName() + " is: " + cartItem.getBook().getQuantity() +
                            "but quantity you want to buy is: " + cartItem.getQuantity());
        }
        for(CartItem cartItem: items){
            Book b = cartItem.getBook();
            b.setQuantity(b.getQuantity() - cartItem.getQuantity());
            bookRepository.save(b);
            BookInOrder bookInOrder = new BookInOrder();
            bookInOrder.setBook(b);
            bookInOrder.setQuantity(cartItem.getQuantity());
            bookInOrderList.add(bookInOrder);
            bookInOrderRepository.save(bookInOrder);
        }
        order.setAddress(address);
        order.setUser(user);
        order.setBookInOrder(bookInOrderList);
        order.setOrderStatus(orderStatusRepository.findByName("in processing")
                .orElseThrow(() -> new EntityNotFoundException("Order status not found with name: in processing")));
        cartService.clearCart(user);
        orderBookRepository.save(order);
    }

    public List<OrderBookWithIdDto> getALlInDto(){
        List<OrderBook> orderDtoList= orderBookRepository.findAll();
        return orderDtoList.stream()
                .map(this::convertWithIdToDto)
                .toList();
    }

    public OrderBookWithIdDto convertWithIdToDto(OrderBook orderBook){
        OrderBookWithIdDto orderBookWithIdDto = new OrderBookWithIdDto();
        orderBookWithIdDto.setId(orderBook.getId());
        orderBookWithIdDto.setEmail(orderBook.getUser().getEmail());
        orderBookWithIdDto.setUsername(orderBook.getUser().getUsername());
        orderBookWithIdDto.setAddress(orderBook.getAddress());
        List<BookWithQuantityDto> bookWithQuantityDtoList = new ArrayList<>();
        List<BookInOrder> orderBookList = orderBook.getBookInOrder();
        for(BookInOrder b: orderBookList){
            BookWithQuantityDto bookWithQuantityDto = new BookWithQuantityDto();
            bookWithQuantityDto.setQuantity(b.getQuantity());
            bookWithQuantityDto.setBookDto(bookService.convertToDto(b.getBook()));
            bookWithQuantityDtoList.add(bookWithQuantityDto);
        }
        orderBookWithIdDto.setStatus(orderBook.getOrderStatus().getName());
        orderBookWithIdDto.setBookWithQuantityDtoList(bookWithQuantityDtoList);
        return orderBookWithIdDto;
    }

    public void setOrderStatus(OrderIdStatusDto dto){
        OrderBook orderBook = orderBookRepository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("order status not found with id: " + dto.getId()));
        OrderStatus orderStatus = orderStatusRepository.findByName(dto.getStatusName())
                .orElseThrow(() -> new EntityNotFoundException("order status not found name: " + dto.getStatusName()));
        orderBook.setOrderStatus(orderStatus);
        orderBookRepository.save(orderBook);
    }
}
