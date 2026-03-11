package net.baradavka.petmanagement.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.baradavka.petmanagement.domain.User;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    public UserDto(String name, String email, Integer age, List<@Valid PetDto> pets) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.pets = pets != null ? pets : new ArrayList<>();
    }

    public UserDto(User user, List<PetDto> pets) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.age = user.getAge();
        this.pets = pets != null ? pets : new ArrayList<>();
    }

    @Null
    private Long id;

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

    @Null(message = "Pets must be managed through /api/pets endpoint")
    private List<@Valid PetDto> pets = new ArrayList<>();
}
