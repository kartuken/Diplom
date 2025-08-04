package ru.minusd.security.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.minusd.security.domain.dto.UserDto;
import ru.minusd.security.domain.dto.UserWithIdDto;
import ru.minusd.security.domain.entity.Role;
import ru.minusd.security.domain.entity.User;
import ru.minusd.security.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;

    public User save(User user) {
        return repository.save(user);
    }


    public User create(User user) {
        if (repository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("User with this username already exist");
        }

        if (repository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("User with this email already exist");
        }
        return save(user);
    }

    public User getByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    }

    public UserDetailsService userDetailsService() {
        return this::getByUsername;
    }

    public User getCurrentUser() {
        var username = SecurityContextHolder.getContext().getAuthentication().getName();
        return getByUsername(username);
    }



    public void getAdmin() {
        var user = getCurrentUser();
        user.setRole(Role.ROLE_ADMIN);
        save(user);
    }

    public void setAdmin(Long id) {
        User user = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        user.setRole(Role.ROLE_ADMIN);
        save(user);
    }

    public Optional<User> findById(Long id){
        return repository.findById(id);
    }



    public void update(String username, UserDto userDto) {
        User user = repository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found with name: " + username));
        user.setUsername(userDto.getUsername());
        user.setPassword(userDto.getPassword());
        user.setEmail(userDto.getEmail());
        repository.save(user);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

    public List<UserWithIdDto> getAllinDto() {
        List<User> userList= repository.findAll();
        return userList.stream()
                .map(this::convertWithIdToDto)
                .toList();
    }

    public UserWithIdDto convertWithIdToDto(User user){
        return new UserWithIdDto(user.getId(), user.getUsername(), user.getEmail(), user.getPassword());
    }
}
