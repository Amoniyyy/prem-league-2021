package ru.premierleague.stats2021.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import ru.premierleague.stats2021.dto.PlayerDto;
import ru.premierleague.stats2021.entity.Player;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PlayerMapper {
    PlayerDto toPlayerDto(Player player);
    List<PlayerDto> toPlayerDtoList(List<Player> players);
}
