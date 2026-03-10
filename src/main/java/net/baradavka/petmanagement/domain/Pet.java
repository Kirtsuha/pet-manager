package net.baradavka.petmanagement.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pet {
    private Long id;
    private String name;
    private Long userId;

    public Pet(Long userId, String name) {
        this.userId = userId;
        this.name = name;
    }
}
