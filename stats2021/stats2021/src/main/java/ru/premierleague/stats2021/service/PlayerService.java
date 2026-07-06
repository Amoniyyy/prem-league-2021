package ru.premierleague.stats2021.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.premierleague.stats2021.dto.PlayerDto;
import ru.premierleague.stats2021.entity.Player;
import ru.premierleague.stats2021.mapper.PlayerMapper;
import ru.premierleague.stats2021.repository.PlayerRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class PlayerService {
    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;

    @Autowired
    public PlayerService(PlayerRepository playerRepository, PlayerMapper playerMapper) {
        this.playerRepository = playerRepository;
        this.playerMapper = playerMapper;
    }

    public Optional<List<PlayerDto>> findByClub(String club){
        return playerRepository.findByClub(club)
                .map(playerMapper::toPlayerDtoList);
    }

    public Optional<PlayerDto> findByName(String name) {
        return playerRepository.findByName(name)
                .map(playerMapper::toPlayerDto);
    }

    public Optional<PlayerDto> findById(Long id) {
        return playerRepository.findById(id)
                .map(playerMapper::toPlayerDto);
    }

    public Player save(Player player) {
        return playerRepository.save(player);
    }

    public List<PlayerDto> findPlayersSorted(String sortBy) {
        List<Player> players = playerRepository.findAll();

        Comparator<Player> comparator;

        switch (sortBy.toLowerCase()) {
            case "goals" -> comparator = Comparator.comparing(Player::getGoals).reversed();
            case "assists" -> comparator = Comparator.comparing(Player::getAssists).reversed();
            case "matches" -> comparator = Comparator.comparing(Player::getMatches).reversed();
            default -> throw new IllegalArgumentException("Unknown sort field: " + sortBy);
        }

        return players.stream()
                .sorted(comparator)
                .map(playerMapper::toPlayerDto)
                .toList();
    }
}
