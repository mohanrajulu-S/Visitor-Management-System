package com.example.visitormanagementsystem.Exception;

public class BadRequestException extends RuntimeException
{
  public BadRequestException(String message)
  {
    super(message);
  }
}
