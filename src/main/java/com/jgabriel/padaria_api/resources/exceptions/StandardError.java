package com.jgabriel.padaria_api.resources.exceptions;

public class StandardError extends RuntimeException {
  public StandardError(String message) {
    super(message);
  }
}
