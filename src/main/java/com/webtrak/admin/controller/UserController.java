package com.webtrak.admin.controller;

import com.webtrak.admin.dto.CreateUserDTO;
import com.webtrak.admin.model.User;
import com.webtrak.admin.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserDTO dto,
                                           @RequestHeader("Authorization") String adminPassword) {
        return ResponseEntity.ok(userService.createUser(dto, adminPassword));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<User> getUserByEmployeeId(@PathVariable String id) {
        return ResponseEntity.ok(userService.getUserByEmployeeId(id));
    }
}
