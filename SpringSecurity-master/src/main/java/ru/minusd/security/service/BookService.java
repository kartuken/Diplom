package ru.minusd.security.service;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityNotFoundException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.minusd.security.domain.dto.BookDto;
import ru.minusd.security.domain.dto.BookInListDto;
import ru.minusd.security.domain.dto.BookWithIdDto;
import ru.minusd.security.domain.entity.Book;
import ru.minusd.security.repository.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;
    private final PublisherRepository publisherRepository;
    @Getter
    private final Path rootLocation;


    @PostConstruct
    public void init() throws IOException {
        Files.createDirectories(rootLocation);
    }

    @Autowired
    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, GenreRepository genreRepository,
                       PublisherRepository publisherRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.genreRepository = genreRepository;
        this.publisherRepository = publisherRepository;
        this.rootLocation = Paths.get("src/main/resources/images");
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
    }

    public List<BookInListDto> findByNameAndAuthor(String name){
        return convertToListDto( bookRepository.filter('%' + name.replace(' ', '%') + '%'));
    }

    public Book create(BookDto bookDto, MultipartFile file) throws IOException {
        BufferedImage image = ImageIO.read(file.getInputStream());
        if (image == null) {
            throw new IllegalArgumentException("File does not image");
        }

        // Проверяем размеры изображения
        int width = image.getWidth();
        int height = image.getHeight();

        if (width != 800 || height != 1200) {
            throw new IllegalArgumentException(
                    String.format("The image size must be 800x1200 pixels. Received: %dx%d", width, height)

            );
        }
        Book book = new Book();
        book.setAuthor(authorRepository.findByName(bookDto.getAuthor())
                .orElseThrow(() -> new EntityNotFoundException("Author not found with name: " + bookDto.getAuthor())));
        book.setGenre(genreRepository.findByName(bookDto.getGenre())
                .orElseThrow(() -> new EntityNotFoundException("Genre not found with name: " + bookDto.getGenre())));
        book.setPublisher(publisherRepository.findByName(bookDto.getPublisher())
                .orElseThrow(() -> new EntityNotFoundException("Publisher not found with name: " + bookDto.getPublisher())));
        book.setName(bookDto.getName());
        book.setDateOfCreation(bookDto.getDateOfCreation());
        book.setQuantity(bookDto.getQuantity());
        book.setPrice(bookDto.getPrice());
        //creation file
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        book.setNameImage(filename);
        Files.copy(file.getInputStream(), rootLocation.resolve(filename));
        return bookRepository.save(book);
    }

    public void delete(Long id) throws IOException {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));
        Path imagePath = rootLocation.resolve(book.getNameImage()).normalize();
        Files.delete(imagePath);
        bookRepository.delete(book);
    }

    public void update(BookDto bookDto, Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));
        book.setGenre(genreRepository.findByName(bookDto.getGenre())
                .orElseThrow(() -> new EntityNotFoundException("Genre not found with name: " + bookDto.getGenre())));
        book.setAuthor((authorRepository.findByName(bookDto.getAuthor())
                .orElseThrow(() -> new EntityNotFoundException("Author not found with name: " + bookDto.getAuthor()))));
        book.setPublisher(publisherRepository.findByName(bookDto.getPublisher())
                .orElseThrow(() -> new EntityNotFoundException("Publisher not found with name: " + bookDto.getPublisher())));
        book.setName(bookDto.getName());
        book.setQuantity(bookDto.getQuantity());
        book.setDateOfCreation(bookDto.getDateOfCreation());
        book.setPrice(bookDto.getPrice());
        bookRepository.save(book);
    }

    public List<BookInListDto> findAll(){
        return bookRepository.findAll().stream()
                .map(book -> {
                    BookInListDto dto = new BookInListDto();
                    dto.setId(book.getId());
                    dto.setName(book.getName());
                    dto.setImageUrl("http://localhost:8080/api/books/images/" + book.getNameImage());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public BookWithIdDto convertWithIdToDto(Book book){
        return new BookWithIdDto(book.getId(), book.getName(), book.getAuthor().getName()
        , book.getPublisher().getName(), book.getQuantity()
                , book.getPrice(), book.getDateOfCreation(), book.getGenre().getName());
    }

    public BookDto convertToDto(Book book){
        return new BookDto(book.getName(), book.getAuthor().getName()
                , book.getPublisher().getName(), book.getQuantity()
                , book.getPrice(), book.getDateOfCreation(), book.getGenre().getName());
    }

    public List<BookInListDto> convertToListDto(List<Book> books){
        return books.stream().map(book -> {
            BookInListDto dto = new BookInListDto();
            dto.setId(book.getId());
            dto.setName(book.getName());
            dto.setImageUrl("http://localhost:8080/api/books/images/" + book.getNameImage());
            return dto;
        })
                .collect(Collectors.toList());
    }
}