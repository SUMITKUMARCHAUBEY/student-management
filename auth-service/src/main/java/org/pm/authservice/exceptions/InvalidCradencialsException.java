package org.pm.authservice.exceptions;

public class InvalidCradencialsException extends RuntimeException {
  public InvalidCradencialsException(String message) {
    super(message);
  }
}
