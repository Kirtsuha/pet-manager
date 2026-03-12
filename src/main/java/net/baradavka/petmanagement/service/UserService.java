package net.baradavka.petmanagement.service;

import lombok.RequiredArgsConstructor;
import net.baradavka.petmanagement.domain.User;

import net.baradavka.petmanagement.exceptions.ResourceNotFoundException;
import net.baradavka.petmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User create(User user) {
        return userRepository.saveUser(user);
    }

    public User update(Long id, User user) {
        if (userRepository.notExist(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        return userRepository.updateUser(id, user);
    }

    public User delete(Long id) {
        if (userRepository.notExist(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        return userRepository.delete(id);
    }

    public User read(Long id) {
        if (userRepository.notExist(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        return userRepository.read(id);
    }
}
