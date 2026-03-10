package net.baradavka.petmanagement.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;

    public UserDto(String name, String email, Integer age, List<@Valid PetDto> pets) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.pets = pets;
    }

    @NotBlank(message = "Username cannot be blank")
    @Size(min=3, max=50, message = "Username length must be between 3 and 50 characters")
    private String name;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email is incorrect")
    @Size(max=255, message = "Email length must be under 255 characters")
    private String email;

    @NotNull(message = "Age is required")
    @Positive(message = "Age must be a positive number")
    @Max(value = 120, message = "Age must be under 120")
    private Integer age;

    private List<@Valid PetDto> pets;
}
