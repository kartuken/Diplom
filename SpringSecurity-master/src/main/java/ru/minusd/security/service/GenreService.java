package ru.minusd.security.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.minusd.security.domain.dto.AuthorWithIdDto;
import ru.minusd.security.domain.dto.GenreDto;
import ru.minusd.security.domain.dto.GenreWithIdDto;
import ru.minusd.security.domain.entity.Author;
import ru.minusd.security.domain.entity.Genre;
import ru.minusd.security.repository.GenreRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {

    private final GenreRepository genreRepository;

    public Genre create(GenreDto genreDto) {
        Genre genre = new Genre();
        genre.setName(genreDto.getName());
        if (genreRepository.existsByName(genreDto.getName())) {
            throw new IllegalArgumentException("Genre with name " + genre.getName() + " already exist");
        }
        return genreRepository.save(genre);
    }

    public void delete(Long id) {
        genreRepository.deleteById(id);
    }

    public void update(Long id, GenreDto genreDto) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Genre not found with id " + id));
        genre.setName(genreDto.getName());
        genreRepository.save(genre);
    }

    public List<GenreWithIdDto> getAllinDto() {
        List<Genre> genreList = genreRepository.findAll();
        return genreList.stream()
                .map(this::convertWithIdToDto)
                .toList();
    }

    public GenreWithIdDto convertWithIdToDto(Genre genre){
        return new GenreWithIdDto(genre.getId(), genre.getName());
    }
}