package tomiks.capsule.controllers.auth;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.config.ReactConfig;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.UserRequestRegister;
import tomiks.capsule.service.UserService;

import java.net.URI;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class RegisterController {

    private final UserService userService;
    private final ReactConfig reactConfig;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserRequestRegister user) {
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(reactConfig.getHost() + reactConfig.getLogin()));

        return userService.registerUser(user) ? ResponseEntity.status(200).headers(headers).body("SUCCESS") : ResponseEntity.badRequest().body("FAILURE");
    }

}
