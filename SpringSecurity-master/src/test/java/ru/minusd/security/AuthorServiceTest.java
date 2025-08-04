package ru.minusd.security;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.minusd.security.domain.dto.AuthorDto;
import ru.minusd.security.domain.dto.AuthorWithIdDto;
import ru.minusd.security.domain.entity.Author;
import ru.minusd.security.repository.AuthorRepository;
import ru.minusd.security.service.AuthorService;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateAuthor_Success() {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setName("John Doe");

        when(authorRepository.existsByName(authorDto.getName())).thenReturn(false);
        when(authorRepository.save(any(Author.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Author createdAuthor = authorService.create(authorDto);

        assertNotNull(createdAuthor);
        assertEquals("John Doe", createdAuthor.getName());
        verify(authorRepository).save(any(Author.class));
    }

    @Test
    public void testCreateAuthor_AlreadyExists() {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setName("John Doe");

        when(authorRepository.existsByName(authorDto.getName())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            authorService.create(authorDto);
        });

        assertEquals("Author with name John Doe already exist", exception.getMessage());
    }

    @Test
    public void testDeleteAuthor_Success() {
        Long authorId = 1L;

        authorService.delete(authorId);

        verify(authorRepository).deleteById(authorId);
    }

    @Test
    public void testUpdateAuthor_Success() {
        Long authorId = 1L;
        AuthorDto authorDto = new AuthorDto();
        authorDto.setName("Jane Doe");

        Author existingAuthor = new Author();
        existingAuthor.setId(authorId);
        existingAuthor.setName("Old Name");

        when(authorRepository.findById(authorId)).thenReturn(Optional.of(existingAuthor));
        when(authorRepository.save(any(Author.class))).thenAnswer(invocation -> invocation.getArgument(0));

        authorService.update(authorId, authorDto);

        assertEquals("Jane Doe", existingAuthor.getName());
        verify(authorRepository).save(existingAuthor);
    }

    @Test
    public void testUpdateAuthor_NotFound() {
        Long authorId = 1L;
        AuthorDto authorDto = new AuthorDto();
        authorDto.setName("Jane Doe");

        when(authorRepository.findById(authorId)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> {
            authorService.update(authorId, authorDto);
        });

        assertEquals("Author not found with id " + authorId, exception.getMessage());
    }

    @Test
    public void testGetAllAuthors() {
        Author author = new Author();
        author.setId(1L);
        author.setName("John Doe");

        when(authorRepository.findAll()).thenReturn(Collections.singletonList(author));

        List<AuthorWithIdDto> authors = authorService.getAllinDto();

        assertEquals(1, authors.size());
        assertEquals("John Doe", authors.get(0).getName());
    }

}