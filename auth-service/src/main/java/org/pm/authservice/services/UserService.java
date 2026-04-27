package org.pm.authservice.services;

import org.pm.authservice.dto.UserRequestDto;
import org.pm.authservice.dto.UserResponseDto;
import org.pm.authservice.dto.ValidateTokenResponseDto;
import org.pm.authservice.exceptions.InvalidCradencialsException;
import org.pm.authservice.exceptions.UserAlreadyExistException;
import org.pm.authservice.exceptions.UserNotFoundException;
import org.pm.authservice.jwtUtil.JwtUtil;
import org.pm.authservice.modal.User;
import org.pm.authservice.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

  JwtUtil jwtUtil;
  BCryptPasswordEncoder bCryptPasswordEncoder;
  UserRepository userRepository;
  public UserService(UserRepository userRepository, JwtUtil jwtUtil) {
    this.jwtUtil = jwtUtil;
    this.bCryptPasswordEncoder = new BCryptPasswordEncoder();
    this.userRepository = userRepository;
  }

  public UserResponseDto addNewUser(UserRequestDto userRequestDto){
    Optional<User> foundUser = userRepository.getUserByEmail(userRequestDto.getEmail());
    if(foundUser.isPresent()) {
      throw new UserAlreadyExistException("User Already Exist With This Email"+" "+userRequestDto.getEmail());
    }
    User newUser = new User();
    newUser.setEmail(userRequestDto.getEmail());
    newUser.setUsername(userRequestDto.getUserName());
    newUser.setPassword(bCryptPasswordEncoder.encode(userRequestDto.getPassword()));
    newUser.setRole(userRequestDto.getRole());
    User savedUser = userRepository.save(newUser);

    UserResponseDto userResponseDto = new UserResponseDto();
    userResponseDto.setUserId(savedUser.getId());
    userResponseDto.setUserName(savedUser.getUsername());
    return userResponseDto;
  }

  public UserResponseDto getUserByUUId(UUID uuid) {
    User foundUser = userRepository.findById(uuid).orElseThrow(()->new UserNotFoundException("User Not Found"));

      UserResponseDto userResponseDto = new UserResponseDto();
      userResponseDto.setUserId(foundUser.getId());
      userResponseDto.setUserName(foundUser.getUsername());
      return userResponseDto;
  }

  public boolean validateToken(String token) {
    return this.jwtUtil.validateToken(token);
  }

  public String login(UserRequestDto userRequestDto) {
    User foundUser = userRepository.getUserByEmail(userRequestDto.getEmail()).orElseThrow(()->new UserNotFoundException("User Not Found"));
    if(!bCryptPasswordEncoder.matches(userRequestDto.getPassword(),foundUser.getPassword())) {
      throw new InvalidCradencialsException("Invalid Credentials");
    }
    return jwtUtil.generateToken(userRequestDto.getEmail(),foundUser.getRole());
  }
}
