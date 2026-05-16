package com.calculadora.controller;

import com.calculadora.dto.UserRequest;
import com.calculadora.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsersController {
    @PostMapping
    public ResponseEntity<UserResponse> criar(@Valid @RequestBody UserRequest request) {
        UserResponse response = new UserResponse("usuario criado", request.getNome(), request.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
