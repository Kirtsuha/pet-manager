package net.baradavka.petmanagement.service;

import net.baradavka.petmanagement.domain.User;
import net.baradavka.petmanagement.dto.UserDto;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public UserDto create(UserDto userDto) {
        User user = new User(
                userDto.getName(),
                userDto.getEmail(),
                userDto.getAge(),
                userDto.getPets()
        )
    }
}
