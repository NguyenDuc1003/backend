package com.example.backend.exception;

public class PermissionNotFoundException extends RuntimeException {
  public PermissionNotFoundException(Long id) {
    super("Không tìm thấy quyền có ID: " + id);
  }
}
