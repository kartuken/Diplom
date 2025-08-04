package ru.minusd.security.domain.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookWithQuantityDto {

    private BookDto bookDto;
    private Integer quantity;
}
