package tomiks.capsule.controllers.auth;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.UserRequestRegister;
import tomiks.capsule.service.UserService;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class RegisterController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserRequestRegister user) {
        return userService.registerUser(user) ? ResponseEntity.ok("SUCCESS") : ResponseEntity.badRequest().body("FAILURE");
    }

}
