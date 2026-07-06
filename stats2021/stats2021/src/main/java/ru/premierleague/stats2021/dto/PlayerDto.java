package ru.premierleague.stats2021.dto;

import jakarta.persistence.Column;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerDto {
    private String name;
    private String club;
    private String nationality;
    private String position;
    private Integer age;
    private Integer matches;
    private Integer starts;
    private Integer mins;
    private Integer goals;
    private Integer assists;
}
