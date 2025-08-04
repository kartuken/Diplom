package ru.minusd.security.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.minusd.security.domain.dto.GenreDto;
import ru.minusd.security.domain.dto.GenreWithIdDto;
import ru.minusd.security.service.GenreService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/genre")
public class GenreController {

    private final GenreService genreService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createGenre(@RequestBody GenreDto genreDto){
        genreService.create(genreDto);
        return "OK";
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteGenre(@PathVariable String id){
        Long idLong = Long.parseLong(id);
        genreService.delete(idLong);
        return "OK";
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateGenre(@PathVariable String id, @RequestBody GenreDto genreDto){
        Long idLong = Long.parseLong(id);
        genreService.update(idLong, genreDto);
        return "OK";
    }

    @GetMapping()
    public List<GenreWithIdDto> index(){
       return genreService.getAllinDto();
    }

}
