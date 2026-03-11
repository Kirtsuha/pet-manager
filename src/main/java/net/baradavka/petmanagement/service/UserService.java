package net.baradavka.petmanagement.service;

import jakarta.validation.ValidationException;
import net.baradavka.petmanagement.domain.User;
import net.baradavka.petmanagement.dto.PetDto;
import net.baradavka.petmanagement.dto.UserDto;
import net.baradavka.petmanagement.exceptions.ResourceNotFoundException;
import net.baradavka.petmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDto create(UserDto dto) {
        User user = new User(
                dto.getName(),
                dto.getEmail(),
                dto.getAge(),
                new ArrayList<>()
        );

        User savedUser = userRepository.saveUser(user);
        return new UserDto(savedUser, null);
    }

    public UserDto update(Long id, UserDto dto) {
        if (!userRepository.exists(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        User user = new User(
                dto.getName(),
                dto.getEmail(),
                dto.getAge(),
                null
        );
        User updatedUser = userRepository.updateUser(id, user);
        return new UserDto(updatedUser, null); // TODO implement Pets
    }

    public void delete(Long id) {
        if (!userRepository.exists(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        userRepository.delete(id);
    }

    public UserDto read(Long id) {
        if (!userRepository.exists(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        User foundUser = userRepository.read(id);
        return new UserDto(foundUser, null); // TODO implement Pets
    }
}
