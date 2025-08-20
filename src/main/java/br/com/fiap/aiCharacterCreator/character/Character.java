package br.com.fiap.aiCharacterCreator.character;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Character {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{character.name.notblank}")
    @Size(min = 3, max = 40)
    private String name;

    @NotBlank
    private String species;

    @Min(1) @Max(100)
    private int startingLevel;

    @NotBlank
    @Size(max = 60)
    private String specialAbility;

    @Size(max = 280)
    private String bio;

    @PastOrPresent(message = "teste")
    private LocalDate creationDate;
}
