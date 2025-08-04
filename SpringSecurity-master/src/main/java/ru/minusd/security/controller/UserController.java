package ru.minusd.security.controller;


import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.minusd.security.domain.dto.UserDto;
import ru.minusd.security.service.UserService;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PutMapping("/update")
    public ResponseEntity<?> updateUser(UserDto userDto, HttpServletRequest httpServletRequest){
        userService.update(httpServletRequest.getUserPrincipal().getName(), userDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        userService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/setAdmin/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> setAdmin(@PathVariable Long id){
        userService.setAdmin(id);
        return ResponseEntity.ok().build();
    }
}
