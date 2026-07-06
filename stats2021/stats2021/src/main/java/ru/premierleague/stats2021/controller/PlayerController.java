package ru.premierleague.stats2021.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.premierleague.stats2021.dto.PlayerDto;
import ru.premierleague.stats2021.entity.Player;
import ru.premierleague.stats2021.service.PlayerService;

import java.util.List;


@RequestMapping("/api/epl/players")
@RestController
public class PlayerController {
    private final PlayerService playerService;

    @Autowired
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    public ResponseEntity<PlayerDto> findByName(@RequestParam("name")
                                                @NotBlank
                                                @Size(min = 2, max = 100) String name) {
        return playerService.findByName(name)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/by-club")
    public ResponseEntity<List<PlayerDto>> getPlayersByClub(@RequestParam("club")
                                                            @NotBlank String club) {
        return playerService.findByClub(club)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<PlayerDto>> getSortedPlayers(@RequestParam String sortBy) {
        try {
            return ResponseEntity.ok(playerService.findPlayersSorted(sortBy));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<Player> save(@RequestBody Player player) {
        Player saved = playerService.save(player);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
