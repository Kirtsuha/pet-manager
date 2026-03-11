package net.baradavka.petmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.baradavka.petmanagement.domain.Pet;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PetDto {
    private Long id;

    public PetDto(String name, Long userId) {
        this.name = name;
        this.userId = userId;
    }

    public PetDto(Pet pet) {
        this.id = pet.getId();
        this.userId = pet.getUserId();
        this.name = pet.getName();
    }

    @NotBlank(message = "Pet name cannot be blank")
    @Size(min=3, max=50, message = "Pet name length must be between 3 and 50 characters")
    private String name;

    @NotNull(message = "User ID cannot be blank")
    private Long userId;
}
