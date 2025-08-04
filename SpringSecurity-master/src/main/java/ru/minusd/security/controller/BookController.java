package ru.minusd.security.controller;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.minusd.security.domain.dto.BookDto;
import ru.minusd.security.domain.dto.BookInListDto;
import ru.minusd.security.domain.entity.Book;
import ru.minusd.security.service.BookService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @PostMapping(path = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book> createBook(
            @RequestPart("bookData") String bookDtoJson,
            @RequestPart("image") MultipartFile image,
            @RequestHeader("Content-Type") String contentType) {
        // Проверяем Content-Type
        if (!contentType.startsWith("multipart/form-data")) {
            throw new IllegalArgumentException("Неверный Content-Type. Ожидается multipart/form-data");
        }
        try {
            // Конвертируем JSON строку в BookDto
            ObjectMapper objectMapper = new ObjectMapper();
            BookDto bookDto = objectMapper.readValue(bookDtoJson, BookDto.class);
            Book createdBook = bookService.create(bookDto, image);
            return ResponseEntity.status(200).build();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteBook(@PathVariable Long id) throws IOException {
        bookService.delete(id);
        return "OK";
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateBook(@RequestBody BookDto bookDto, @PathVariable Long id){
        bookService.update(bookDto, id);
        return "OK";
    }


    @GetMapping()
    public List<BookInListDto> getAllBooks() {
        return bookService.findAll();
    }

    @GetMapping("/images/{filename:.+}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        try {
            Path file = bookService.getRootLocation().resolve(filename);
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_TYPE, Files.probeContentType(file))
                        .body(resource);
            } else {
                throw new RuntimeException("Could not read the file!");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error: " + e.getMessage());
        }
    }

    @GetMapping("/find/{name}")
    public List<BookInListDto> getAllBooksByName(@PathVariable String name) {
        return bookService.findByNameAndAuthor(name);
    }
}