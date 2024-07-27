package tomiks.capsule.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.Role;
import tomiks.capsule.services.UserService;

import java.util.Collections;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class RegisterController {

    private final UserService userService;

//    @GetMapping("/register")
//    public String openRegisterPage(Model model) {
//        model.addAttribute("user", new User());
//        return "register";
//    }
//
//    @PostMapping("/register")
//    public String registerUser(@ModelAttribute User user) {
//        return userService.registerUser(user) ? "redirect:/login" : "redirect:/register";
//    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        return userService.registerUser(user) ? ResponseEntity.ok("SUCCESS") : ResponseEntity.badRequest().body("FAILURE");
    }

}
