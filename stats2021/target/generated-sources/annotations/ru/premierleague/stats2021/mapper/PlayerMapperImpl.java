package ru.premierleague.stats2021.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import ru.premierleague.stats2021.dto.PlayerDto;
import ru.premierleague.stats2021.entity.Player;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-06T09:47:21+0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 26.0.1 (Oracle Corporation)"
)
@Component
public class PlayerMapperImpl implements PlayerMapper {

    @Override
    public PlayerDto toPlayerDto(Player player) {
        if ( player == null ) {
            return null;
        }

        PlayerDto.PlayerDtoBuilder playerDto = PlayerDto.builder();

        playerDto.name( player.getName() );
        playerDto.club( player.getClub() );
        playerDto.nationality( player.getNationality() );
        playerDto.position( player.getPosition() );
        playerDto.age( player.getAge() );
        playerDto.matches( player.getMatches() );
        playerDto.starts( player.getStarts() );
        playerDto.mins( player.getMins() );
        playerDto.goals( player.getGoals() );
        playerDto.assists( player.getAssists() );

        return playerDto.build();
    }

    @Override
    public List<PlayerDto> toPlayerDtoList(List<Player> players) {
        if ( players == null ) {
            return null;
        }

        List<PlayerDto> list = new ArrayList<PlayerDto>( players.size() );
        for ( Player player : players ) {
            list.add( toPlayerDto( player ) );
        }

        return list;
    }
}
