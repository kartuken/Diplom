package ru.minusd.security.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.minusd.security.domain.dto.PublisherDto;
import ru.minusd.security.domain.dto.PublisherWithIdDto;
import ru.minusd.security.service.PublisherService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/publisher")
public class PublisherController {

    private final PublisherService publisherService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createPublisher(@RequestBody PublisherDto publisherDto){
        publisherService.create(publisherDto);
        return "OK";
    }

    @PutMapping("/update/{id}")
    public String updatePublisher(@RequestBody PublisherDto publisherDto, @PathVariable Long id){
        publisherService.update(id, publisherDto);
        return "OK";
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deletePublisher(@PathVariable Long id){
        publisherService.delete(id);
        return "OK";
    }

    @GetMapping()
    public List<PublisherWithIdDto> index(){
        List<PublisherWithIdDto> ret = publisherService.getAllinDto();
        System.out.println(ret);
        return ret;
    }
}
