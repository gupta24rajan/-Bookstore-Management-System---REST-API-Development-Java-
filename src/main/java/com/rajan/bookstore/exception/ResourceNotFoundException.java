package com.rajan.bookstore.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
// now will get  clean error response
/*
       {
        "message": "Book not found",
        "status": 404
        }

 */