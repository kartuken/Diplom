package ru.minusd.security.domain.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderBookWithIdDto {

    private Long id;
    private String address;
    private String username;
    private String email;
    private String status;
    private List<BookWithQuantityDto> bookWithQuantityDtoList;
}
