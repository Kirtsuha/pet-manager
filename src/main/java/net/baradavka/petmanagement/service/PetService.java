package net.baradavka.petmanagement.service;

import lombok.RequiredArgsConstructor;
import net.baradavka.petmanagement.domain.Pet;
import net.baradavka.petmanagement.dto.PetDto;
import net.baradavka.petmanagement.exceptions.ResourceNotFoundException;
import net.baradavka.petmanagement.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PetService {
    private final PetRepository petRepository;

    public Pet create(Pet pet) {
        return petRepository.create(pet);
    }

    public Pet read(Long id) {
        if (!petRepository.exist(id)) {
            throw new ResourceNotFoundException("Pet not found");
        }
        return petRepository.read(id);
    }

    public Pet update(Long id, Pet pet) {
        if (!petRepository.exist(id)) {
            throw new ResourceNotFoundException("Pet not found");
        }
        return petRepository.update(id, pet);
    }

    public Pet delete(Long id) {
        if (!petRepository.exist(id)) {
            throw new ResourceNotFoundException("Pet not found");
        }
        return petRepository.delete(id);
    }
}
