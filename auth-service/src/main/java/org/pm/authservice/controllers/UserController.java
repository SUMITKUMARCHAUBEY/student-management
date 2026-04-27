package org.pm.authservice.controllers;

import jakarta.validation.Valid;
import org.pm.authservice.dto.UserRequestDto;
import org.pm.authservice.dto.UserResponseDto;
import org.pm.authservice.dto.ValidateTokenResponseDto;
import org.pm.authservice.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class UserController {

  UserService userService;
  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping("/user/{id}")
  public UserResponseDto getUser(@PathVariable String id) {
    UUID uuid = UUID.fromString(id);
    return userService.getUserByUUId(uuid);
  }

  @PostMapping("/user")
  public UserResponseDto postUser(@RequestBody @Valid UserRequestDto user) {
   return userService.addNewUser(user);
  }

  @GetMapping("/validate")
  public ResponseEntity<Void> validateToken(@RequestHeader("Authorization") String header){
    if(header==null || !header.startsWith("Bearer ")) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    String token = header.substring(7);
    System.out.println(token);
    return userService.validateToken(token)?ResponseEntity.ok().build():ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
  }

  @PostMapping("/login")
  public String login(@RequestBody UserRequestDto user){
    return userService.login(user);
  }

}
