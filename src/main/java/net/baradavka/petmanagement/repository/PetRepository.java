package net.baradavka.petmanagement.repository;

import lombok.RequiredArgsConstructor;
import net.baradavka.petmanagement.domain.Pet;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class PetRepository {
    private final HashMap<Long, Pet> petMap = new HashMap<>();
    private Long counterId = 0L;

    public Pet create(Pet pet) {
        pet.setId(counterId++);
        petMap.put(pet.getId(), pet);
        return pet;
    }

    public boolean notExist(Long id) {
        return !petMap.containsKey(id);
    }

    public Pet update(Long id, Pet pet) {
        pet.setId(id);
        petMap.put(pet.getId(), pet);
        return pet;
    }

    public Pet delete(Long id) {
        return petMap.remove(id);
    }

    public Pet read(Long id) {
        return petMap.get(id);
    }
}
