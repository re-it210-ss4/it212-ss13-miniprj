package com.technova.eshop.controller;

import com.technova.eshop.entity.User;
import com.technova.eshop.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping("/{userId}/role")
    public ResponseEntity<User> assignRole(@PathVariable Long userId, @RequestParam String roleName) {
        return ResponseEntity.ok(userService.assignRoleToUser(userId, roleName));
    }
}
