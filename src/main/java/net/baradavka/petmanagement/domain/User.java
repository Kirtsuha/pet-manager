package net.baradavka.petmanagement.domain;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private List<Pet> pets;

    public User(String name, String email, Integer age, List<Pet> pets) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.pets = pets;
    }
}
