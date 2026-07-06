package ru.premierleague.stats2021.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.premierleague.stats2021.entity.Player;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    Optional<List<Player>> findByClub(String club);
    Optional<Player> findByName(String name);
}
