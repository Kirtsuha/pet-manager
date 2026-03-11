package net.baradavka.petmanagement.service;

import lombok.RequiredArgsConstructor;
import net.baradavka.petmanagement.domain.Pet;
import net.baradavka.petmanagement.domain.User;
import net.baradavka.petmanagement.dto.PetDto;
import net.baradavka.petmanagement.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PetUserOrchestrator {
    private final UserService userService;
    private final PetService petService;

    public UserDto createUser(UserDto dto) {
        User user = new User(
                dto.getName(),
                dto.getEmail(),
                dto.getAge(),
                null
        );
        return new UserDto(userService.create(user), null);
    }

    public UserDto readUser(Long id) {
        User user = userService.read(id);
        var pets = printPets(user);
        return new UserDto(user, pets);
    }

    public UserDto updateUserWithPets(Long userId, UserDto dto) {
        User user = new User(
                dto.getName(),
                dto.getEmail(),
                dto.getAge(),
                null
        );
        User updatedUser = userService.update(userId, user);
        var pets = printPets(user);
        return new UserDto(userService.update(userId, user), pets);
    }

    public UserDto deleteUserWithPets(Long userId) {
        User user = userService.delete(userId);
        var pets = printPets(user);
        return new UserDto(user, pets);
    }


    public PetDto createPetWithUser(PetDto dto) {
        Pet pet = new Pet(
                dto.getUserId(),
                dto.getName()
        );
        User user = userService.read(pet.getUserId());
        Pet savedPet = petService.create(pet);

        var petList = user.getPetsId();
        petList.add(savedPet.getId());

        user.setPetsId(petList);
        userService.update(user.getId(), user);
        return new PetDto(savedPet);
    }

    public PetDto readPet(Long id) {
        return new PetDto(petService.read(id));
    }

    public PetDto updatePet(Long id, PetDto dto) {
        Pet pet = new Pet(
                dto.getUserId(),
                dto.getName()
        );
        return new PetDto(petService.update(id, pet));
    }

    public PetDto deletePetWithUser(Long id) {
        Pet deletedPet = petService.delete(id);
        User user = userService.read(deletedPet.getUserId());

        var petList = user.getPetsId();
        petList.remove(deletedPet.getId());

        user.setPetsId(petList);
        userService.update(user.getId(), user);
        return new PetDto(deletedPet);
    }

    private List<PetDto> printPets(User user) {
        return user.getPetsId().stream()
                .map(petService::delete)
                .map(PetDto::new)
                .toList();
    }
}
