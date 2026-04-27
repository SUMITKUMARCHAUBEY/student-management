package org.pm.authservice.dto;

import lombok.Data;

@Data
public class ValidateTokenResponseDto {
  Integer status;
  String message;
  String token;
}
