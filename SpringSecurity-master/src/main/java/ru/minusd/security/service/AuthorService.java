package ru.minusd.security.service;


import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ru.minusd.security.domain.dto.AuthorDto;
import ru.minusd.security.domain.dto.AuthorWithIdDto;
import ru.minusd.security.domain.entity.Author;
import ru.minusd.security.repository.AuthorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    public Author create(AuthorDto authorDto){
        Author author = new Author();
        author.setName(authorDto.getName());
        if (authorRepository.existsByName(authorDto.getName())) {
            throw new IllegalArgumentException("Author with name " + authorDto.getName() + " already exist");}
        return authorRepository.save(author);
    }

    public void delete(Long id){
        authorRepository.deleteById(id);
    }

    public void update(Long id, AuthorDto authorDto) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author not found with id " + id));
        author.setName(authorDto.getName());
        authorRepository.save(author);
    }

    public List<AuthorWithIdDto> getAllinDto() {
        List<Author> authorList= authorRepository.findAll();
        return authorList.stream()
                .map(this::convertWithIdToDto)
                .toList();
    }

    public AuthorWithIdDto convertWithIdToDto(Author author){
        return new AuthorWithIdDto(author.getId(), author.getName());
    }

    public Page<AuthorWithIdDto> getAllAuthors(Pageable pageable) {
        return toDtoPage(authorRepository.findAll(pageable));
    }
    public AuthorWithIdDto toDto(Author author) {
        return new AuthorWithIdDto(author.getId(), author.getName());
    }

    public Page<AuthorWithIdDto> toDtoPage(Page<Author> authorPage) {
        return authorPage.map(this::toDto);
    }
}
