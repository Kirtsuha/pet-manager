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

    public PetDto create(PetDto dto) {
        Pet pet = new Pet(
                dto.getUserId(),
                dto.getName()
        );
        Pet savedPet = petRepository.create(pet);
        return new PetDto(savedPet);
    }

    public PetDto update(Long id, PetDto dto) {
        if (!petRepository.exist(id)) {
            throw new ResourceNotFoundException("Pet not found");
        }
        Pet pet = new Pet(
                dto.getUserId(),
                dto.getName()
        );
        Pet updatedPet = petRepository.update(id, pet);
        return new PetDto(updatedPet);
    }

    public void delete(Long id) {
        if (!petRepository.exist(id)) {
            throw new ResourceNotFoundException("Pet not found");
        }
        petRepository.delete(id);
    }

    public PetDto read(Long id) {
        if (!petRepository.exist(id)) {
            throw new ResourceNotFoundException("Pet not found");
        }
        Pet pet = petRepository.read(id);
        return new PetDto(pet);
    }

    public List<PetDto> listIdToListPet(List<Long> listId) {
        return listId.stream()
                .map(petRepository::read)
                .map(PetDto::new)
                .toList();
    }
}
