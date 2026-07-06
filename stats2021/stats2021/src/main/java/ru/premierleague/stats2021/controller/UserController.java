package ru.premierleague.stats2021.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import ru.premierleague.stats2021.dto.UserDto;
import ru.premierleague.stats2021.service.UserService;

import java.nio.file.AccessDeniedException;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/profile")
    public UserDto getCurrentUser(@AuthenticationPrincipal UserDetails userDetails) throws ChangeSetPersister.NotFoundException {
        String email = userDetails.getUsername();
        return userService.getUserByEmail(email);
    }
}