package ru.premierleague.stats2021.service;

import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.security.core.AuthenticationException;
import ru.premierleague.stats2021.dto.JwtAuthenticationDto;
import ru.premierleague.stats2021.dto.RefreshTokenDto;
import ru.premierleague.stats2021.dto.UserCredentialsDto;
import ru.premierleague.stats2021.dto.UserDto;

public interface UserService {
    JwtAuthenticationDto singIn(UserCredentialsDto userCredentialsDto) throws AuthenticationException;
    JwtAuthenticationDto refreshToken(RefreshTokenDto refreshTokenDto) throws Exception;
    UserDto getUserById(String id) throws ChangeSetPersister.NotFoundException;
    UserDto getUserByEmail(String email) throws ChangeSetPersister.NotFoundException;
    String addUser(UserDto user);
}