package ru.minusd.security.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.minusd.security.domain.dto.AuthorDto;
import ru.minusd.security.domain.dto.AuthorWithIdDto;
import ru.minusd.security.service.AuthorService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/author")
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createAuthor(@RequestBody AuthorDto authorDto){
        authorService.create(authorDto);
        return "OK";
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteAuthor(@PathVariable Long id){
        authorService.delete(id);
        return "OK";
    }

    @PutMapping("/update/{authorName}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateAuthor(@RequestBody AuthorDto authorDto, @PathVariable Long id){
        authorService.update(id, authorDto);
        return "OK";
    }

    @GetMapping()
    public Page<AuthorWithIdDto> getAllAuthors(@PageableDefault(size = 10) Pageable pageable) {
        return authorService.getAllAuthors(pageable);
    }
}
