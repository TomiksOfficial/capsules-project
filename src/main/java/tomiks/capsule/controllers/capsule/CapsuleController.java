package tomiks.capsule.controllers.capsule;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.config.roles.ModeratorRole;
import tomiks.capsule.config.roles.UserRole;
import tomiks.capsule.model.User;
import tomiks.capsule.model.capsule.*;
import tomiks.capsule.service.CapsuleService;
import tomiks.capsule.service.UserService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class CapsuleController {
	private final UserService userService;
	private final CapsuleService capsuleService;

	@UserRole
	@PostMapping("/v1/create_capsule")
	public ResponseEntity<Capsule> createCapsule(
			@Validated(CapsuleRequest.WithoutUrl.class) @RequestBody CapsuleRequest capsule
	) {
		User user = userService.getCurrentUser();

		Capsule capsuleEntity = capsuleService.createCapsule(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK)
							 .body(capsuleEntity);
	}

	@UserRole
	@PostMapping("/v1/create_capsule_url")
	public ResponseEntity<Capsule> createCapsuleUrl(
			@Validated(CapsuleRequest.WithUrl.class) @RequestBody CapsuleRequest capsule
	) {
		User user = userService.getCurrentUser();

		Capsule capsuleEntity = capsuleService.createCapsuleUrl(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK)
							 .body(capsuleEntity);
	}

	@UserRole
	@GetMapping("/v1/get_capsules")
	public ResponseEntity<List<Capsule>> getCapsules(
			@RequestParam(value = "self", defaultValue = "false") Boolean self
	) {
		User user = userService.getCurrentUser();

		return Boolean.TRUE.equals(self) ? ResponseEntity.ok(capsuleService.getSelfCapsules(user))
										 : ResponseEntity.ok(capsuleService.getSendCapsules(user));
	}

	@UserRole
	@PostMapping("/v1/delete_capsule")
	public ResponseEntity<String> deleteCapsule(@Validated @RequestBody CapsuleRequestDelete capsule) {
		User user = userService.getCurrentUser();

		return ResponseEntity.status(
									 capsuleService.deleteCapsule(capsule, user) == 0 ? HttpStatus.BAD_REQUEST : HttpStatus.OK)
							 .body("success delete");
	}

	@UserRole
	@GetMapping("/v1/activate_capsule")
	public ResponseEntity<String> activateCapsule(@RequestParam(value = "url", defaultValue = "") String url) {
		User user = userService.getCurrentUser();

		if (url == null || url.isEmpty()) {
			return ResponseEntity.badRequest().body("Url is empty");
		}

		if (user == null) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Need Log IN");
		}

		if (!capsuleService.activateCapsule(url, user)) {
			return ResponseEntity.badRequest().body("Capsule is not found");
		}

		return ResponseEntity.status(HttpStatus.OK).body("Capsule is activated");
	}

	@UserRole
	@PostMapping("/v1/update_capsule")
	public ResponseEntity<Capsule> updateCapsule(@Validated @RequestBody CapsuleRequestUpdate capsule) {
		User user = userService.getCurrentUser();

		Capsule capsuleEntity = capsuleService.updateCapsule(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK)
							 .body(capsuleEntity);
	}

	@ModeratorRole
	@PostMapping("/v1/moderate_capsule")
	public ResponseEntity<Capsule> moderateCapsule(@Validated @RequestBody CapsuleRequestModerate capsule) {
		User user = userService.getCurrentUser();

		Capsule capsuleEntity = capsuleService.moderateCapsule(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK)
							 .body(capsuleEntity);
	}

	@ModeratorRole
	@GetMapping("/v1/get_all_capsules")
	public ResponseEntity<List<Capsule>> getAllCapsules(
			@RequestParam(value = "edited", defaultValue = "false") Boolean edited,
			@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "10") Integer size
	) {
		if (edited == null) {
			return ResponseEntity.badRequest().body(null);
		}

		List<Capsule> capsuleList = capsuleService.getAllCapsule(edited, page, size);

		return capsuleList == null ? ResponseEntity.badRequest().body(null) : ResponseEntity.ok(capsuleList);
	}
}
