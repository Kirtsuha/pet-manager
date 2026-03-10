package net.baradavka.petmanagement.controllers;

import lombok.RequiredArgsConstructor;
import net.baradavka.petmanagement.dto.UserDto;
import net.baradavka.petmanagement.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/user")
    public ResponseEntity<UserDto> createUser (@RequestBody UserDto userDto) {
        UserDto createdUser = userService.create(userDto);
    }
}
