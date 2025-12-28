package com.demo.webappbackend; // 确认包名正确

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired // 自动注入UserService，同一包无需导入
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers() { // User同一包，无需导入
        return userService.findAllUsers();
    }

    @PostMapping
    public User addUser(@RequestBody User user) { // User同一包，无需导入
        return userService.saveUser(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}