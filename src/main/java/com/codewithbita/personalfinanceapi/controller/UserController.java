package com.codewithbita.personalfinanceapi.controller;

import com.codewithbita.personalfinanceapi.model.UserModel;
import com.codewithbita.personalfinanceapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserModel.CreateUserModel model) {
        UserModel.ResponseModel userModel = userService.createUser(model);
        return ResponseEntity.ok(userModel);
    }

    @GetMapping("/get-user/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        UserModel.ResponseModel userModel = userService.getUser(id);
        return ResponseEntity.ok(userModel);
    }

    @PostMapping("/delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }
}