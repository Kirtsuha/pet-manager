package net.baradavka.petmanagement.domain;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private List<Long> petsId;

    public User(String name, String email, Integer age, List<Long> petsId) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.petsId = petsId == null ? new ArrayList<>() : petsId;
    }
}
