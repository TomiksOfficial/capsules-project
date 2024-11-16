package tomiks.capsule.controllers.auth;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.config.ReactConfig;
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
	public ResponseEntity<String> registerUser(@Validated @RequestBody UserRequestRegister user) {
		HttpHeaders headers = new HttpHeaders();
		headers.setLocation(URI.create(reactConfig.getHost() + reactConfig.getLogin()));

		return userService.registerUser(user) ? ResponseEntity.status(HttpStatus.OK).headers(headers).body("SUCCESS")
											  : ResponseEntity.badRequest().body("FAILURE");
	}

}
