package com.rajan.bookstore.exception;


public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
// now will get  clean error response
/*
 {
  "timestamp": "2026-05-25T13:40:12.890",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Book not found with ID: 9999",
  "path": "/api/v1/books/9999",
  "validationErrors": null
 }

 */