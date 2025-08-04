package ru.minusd.security.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.minusd.security.domain.dto.GenreWithIdDto;
import ru.minusd.security.domain.dto.OrderBookWithIdDto;
import ru.minusd.security.domain.dto.OrderStatusDto;
import ru.minusd.security.domain.dto.OrderStatusWithIdDto;
import ru.minusd.security.domain.entity.Genre;
import ru.minusd.security.domain.entity.OrderStatus;
import ru.minusd.security.repository.OrderStatusRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderStatusService {

    private final OrderStatusRepository orderStatusRepository;

    public OrderStatus create(OrderStatusDto orderStatusDto){
        OrderStatus orderStatus = new OrderStatus();
        orderStatus.setName(orderStatusDto.getName());
        if (orderStatusRepository.existsByName(orderStatusDto.getName())) {
            throw new IllegalArgumentException("OrderStatus with name " + orderStatus.getName() + " already exist");}
        return orderStatusRepository.save(orderStatus);
    }

    public void delete(Long id){
        orderStatusRepository.deleteById(id);
    }

    public void update(Long id, OrderStatusDto orderStatusDto){
        OrderStatus orderStatus = orderStatusRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("OrderStatus not found with id " + id));
        orderStatus.setName(orderStatusDto.getName());
        orderStatusRepository.save(orderStatus);
    }

    public List<OrderStatusWithIdDto> getAllinDto() {
        List<OrderStatus> orderStatusList= orderStatusRepository.findAll();
        return orderStatusList.stream()
                .map(this::convertWithIdToDto)
                .toList();
    }

    public OrderStatusWithIdDto convertWithIdToDto(OrderStatus orderStatus){
        return new OrderStatusWithIdDto(orderStatus.getId(), orderStatus.getName());
    }
}