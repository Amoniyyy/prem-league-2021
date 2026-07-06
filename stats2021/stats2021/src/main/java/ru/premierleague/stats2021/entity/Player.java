package ru.premierleague.stats2021.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "players")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "club")
    private String club;

    @Column(name = "nationality")
    private String nationality;

    @Column(name = "position")
    private String position;

    @Column(name = "age")
    private Integer age;

    @Column(name = "matches")
    private Integer matches;

    @Column(name = "starts")
    private Integer starts;

    @Column(name = "mins")
    private Integer mins;

    @Column(name = "goals")
    private Integer goals;

    @Column(name = "assists")
    private Integer assists;

    @Column(name = "passes_attempted")
    private Integer passesAttempted;

    @Column(name = "perc_passes_completed")
    private Double percPassesCompleted;

    @Column(name = "penalty_goals")
    private Integer penaltyGoals;

    @Column(name = "penalty_attempted")
    private Integer penaltyAttempted;

    @Column(name = "xg")
    private Double xG;

    @Column(name = "xa")
    private Double xA;

    @Column(name = "yellow_cards")
    private Integer yellowCards;

    @Column(name = "red_cards")
    private Integer redCards;
}
