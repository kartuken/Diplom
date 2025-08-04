package ru.minusd.security.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.minusd.security.domain.dto.OrderStatusDto;
import ru.minusd.security.domain.dto.OrderStatusWithIdDto;
import ru.minusd.security.service.OrderStatusService;

import java.util.List;

@RestController
@RequestMapping("/api/orderStatus")
@RequiredArgsConstructor
public class OrderStatusController {


    private final OrderStatusService orderStatusService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createOrderStatus(@RequestBody OrderStatusDto orderStatusDto){
        orderStatusService.create(orderStatusDto);
        return "OK";
    }
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteGenre(@PathVariable String id){
        Long idLong = Long.parseLong(id);
        orderStatusService.delete(idLong);
        return "OK";
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateGenre(@PathVariable String id, @RequestBody OrderStatusDto orderStatusDto){
        Long idLong = Long.parseLong(id);
        orderStatusService.update(idLong, orderStatusDto);
        return "OK";
    }

    @GetMapping()
    public List<OrderStatusWithIdDto> index(){
        return orderStatusService.getAllinDto();
    }
}
