package net.baradavka.petmanagement.controllers;

import lombok.RequiredArgsConstructor;
import net.baradavka.petmanagement.dto.UserDto;
import net.baradavka.petmanagement.service.PetUserOrchestrator;
import net.baradavka.petmanagement.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final PetUserOrchestrator userService;

    @PostMapping
    public ResponseEntity<UserDto> createUser (
            @RequestBody UserDto userDto
    ) {
        UserDto createdUser = userService.createUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser (
            @PathVariable Long id,
            @RequestBody UserDto userDto
    ) {
        UserDto updatedUser = userService.updateUserWithPets(id, userDto);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(
            @PathVariable Long id
    ) {
        userService.deleteUserWithPets(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(
            @PathVariable Long id
    ) {
        UserDto user = userService.readUser(id);
        return ResponseEntity.ok(user);
    }
}
