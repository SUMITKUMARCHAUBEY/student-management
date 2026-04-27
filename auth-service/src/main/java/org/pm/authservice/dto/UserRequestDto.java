package org.pm.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestDto {
  @NotNull( message = "User name is required")
  @Size(min = 3, max = 20, message = "User name must be between 3 and 20 characters")
  private String userName;

  @NotNull( message = "Email is required")
  @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
          message = "Invalid email format")
  private String email;

  @NotNull( message = "Password is required")
  @Size(min = 6, max = 20, message = "Password must be between 6 and 20 characters")
  private String password;
  @NotNull( message = "Role is required")
  private String role;
}
