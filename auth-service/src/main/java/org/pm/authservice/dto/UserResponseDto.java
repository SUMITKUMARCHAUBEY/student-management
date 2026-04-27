package org.pm.authservice.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class UserResponseDto {
  private UUID userId;
  private String userName;
}

