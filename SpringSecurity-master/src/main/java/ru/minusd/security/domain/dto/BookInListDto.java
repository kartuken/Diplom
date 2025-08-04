package ru.minusd.security.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookInListDto {
    private Long id;
    private String name;
    private String imageUrl;
}
