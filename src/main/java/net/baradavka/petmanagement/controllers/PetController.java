package net.baradavka.petmanagement.controllers;

import lombok.RequiredArgsConstructor;
import net.baradavka.petmanagement.dto.PetDto;
import net.baradavka.petmanagement.service.PetService;
import net.baradavka.petmanagement.service.PetUserOrchestrator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/pets")
public class PetController {
    private final PetUserOrchestrator petService;

    @PostMapping
    public ResponseEntity<PetDto> post(@RequestBody PetDto dto) {
        PetDto createdPet = petService.createPetWithUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPet);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetDto> put(
            @PathVariable Long id,
            @RequestBody PetDto dto
    ) {
        PetDto updatedPet = petService.updatePet(id, dto);
        return ResponseEntity.ok(updatedPet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PetDto> delete(@PathVariable Long id) {
        petService.deletePetWithUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetDto> get(@PathVariable Long id) {
        PetDto dto = petService.readPet(id);
        return ResponseEntity.ok(dto);
    }
}
