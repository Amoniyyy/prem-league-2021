package ru.premierleague.stats2021.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDto {
    @NotNull
    @NotBlank
    String userId;

    @NotNull
    @NotBlank
    @Size(min = 2, max = 100)
    String firstName;

    @NotNull
    @NotBlank
    @Size(min = 2, max = 100)
    String lastName;

    @NotNull
    @NotBlank
    @Size(min = 5, max = 100)
    String email;

    @NotNull
    @NotBlank
    @Size(min = 5, max = 100)
    String password;
}
