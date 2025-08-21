package tomiks.capsule.controllers.auth;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.config.ReactConfig;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.UserRequestLogin;
import tomiks.capsule.service.UserService;

import java.net.URI;
import java.util.Arrays;

@Slf4j
@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class AuthController {
	private final UserService userService;
	private final ReactConfig reactConfig;

	@PostMapping("/login")
	public ResponseEntity<User> authenticate(HttpServletRequest request, @Validated @RequestBody UserRequestLogin user
	) {
		try {
			request.login(user.login(), user.password());

//			HttpHeaders headers = new HttpHeaders();
//			headers.setLocation(URI.create(reactConfig.getHost()));

			return ResponseEntity.status(HttpStatus.OK)
								 .body(userService.getUserByEmailOrUsername(user.login()));
		} catch (Exception e) {

			if (request.getRemoteUser() != null) {
				return ResponseEntity.status(HttpStatus.OK)
									 .body(userService.getUserByEmailOrUsername(request.getRemoteUser()));
			}

			return ResponseEntity.status(400).body(null);
		}
	}

	@GetMapping("/check-auth")
	public ResponseEntity<User> checkAuth(HttpServletRequest request) {
		if (request.getRemoteUser() != null) {
			return ResponseEntity.status(HttpStatus.OK)
								 .body(userService.getUserByEmailOrUsername(request.getRemoteUser()));
		}

		return ResponseEntity.status(200).body(null);
	}

	@PostMapping("/logout")
	public ResponseEntity<String> logout(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		SecurityContextHolder.clearContext();

		if (session != null) {
			session.invalidate();
		}

		System.out.println("LOGOUT");

		Arrays.stream(request.getCookies()).forEach(cookie -> cookie.setMaxAge(0));

//		HttpHeaders headers = new HttpHeaders();
//		headers.setLocation(URI.create(reactConfig.getHost() + reactConfig.getLogin()));

		return ResponseEntity.status(200).body("SUCCESS LOGOUT");
	}
}
