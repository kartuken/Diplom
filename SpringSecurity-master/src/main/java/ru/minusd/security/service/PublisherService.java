package ru.minusd.security.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.minusd.security.domain.dto.GenreWithIdDto;
import ru.minusd.security.domain.dto.PublisherDto;
import ru.minusd.security.domain.dto.PublisherWithIdDto;
import ru.minusd.security.domain.entity.Genre;
import ru.minusd.security.domain.entity.Publisher;
import ru.minusd.security.repository.PublisherRepository;

import java.util.List;


@Service
@RequiredArgsConstructor
public class PublisherService {

    private final PublisherRepository publisherRepository;

    public void create(PublisherDto PublisherDto){
        Publisher publisher = new Publisher();
        publisher.setName(PublisherDto.getName());
        if (publisherRepository.existsByName(publisher.getName())) {
            throw new IllegalArgumentException("Publisher with name " + publisher.getName() + " already exist");}
        publisherRepository.save(publisher);
    }

    public void delete(Long id){
        publisherRepository.deleteById(id);
    }

    public void update(Long id, PublisherDto PublisherDto) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Publisher not found with id " + id));
        publisher.setName(PublisherDto.getName());
        publisherRepository.save(publisher);
    }

    public List<PublisherWithIdDto> getAllinDto() {
        List<Publisher> publisherWithIdDtoList= publisherRepository.findAll();
        return publisherWithIdDtoList.stream()
                .map(this::convertWithIdToDto)
                .toList();
    }

    public PublisherWithIdDto convertWithIdToDto(Publisher publisher){
        return new PublisherWithIdDto(publisher.getId(), publisher.getName());
    }
}
              