package tomiks.capsule.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tomiks.capsule.model.User;
import tomiks.capsule.repository.UserRepository;

@RestController
@AllArgsConstructor
public class TestController {

    private final UserRepository userRepository;

    @GetMapping("/{userId}")
    public User test(@PathVariable Long userId) {
        if (userId == null) {
            return new User();
        }

        return userRepository.findById(userId).orElse(new User());
    }

}
