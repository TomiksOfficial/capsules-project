package tomiks.capsule.controllers.capsule;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.config.roles.ModeratorRole;
import tomiks.capsule.config.roles.UserRole;
import tomiks.capsule.model.User;
import tomiks.capsule.model.capsule.*;
import tomiks.capsule.service.CapsuleService;

import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class CapsuleController {
	private CapsuleService capsuleService;

	@UserRole
	@PostMapping("/v1/create_capsule")
	public ResponseEntity<Capsule> createCapsule(@RequestBody CapsuleRequest capsule) {
		User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
				(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

		Capsule capsuleEntity = capsuleService.createCapsule(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK).body(capsuleEntity);
	}

	@UserRole
	@PostMapping("/v1/create_capsule_url")
	public ResponseEntity<?> createCapsuleUrl(@RequestBody CapsuleRequest capsule) {
		User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
				(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

		Capsule capsuleEntity = capsuleService.createCapsuleUrl(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK).body(capsuleEntity);
	}

	@UserRole
	@GetMapping("/v1/get_capsules")
	public ResponseEntity<List<Capsule>> GetCapsules(
			@RequestParam(value = "self", defaultValue = "false") Boolean self
	) {
		User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
				(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

		return self ? ResponseEntity.ok(capsuleService.getSelfCapsules(user)) : ResponseEntity.ok(capsuleService.getSendCapsules(user));
	}

	@UserRole
	@PostMapping("/v1/delete_capsule")
	public ResponseEntity<Capsule> deleteCapsule(@RequestBody CapsuleRequestDelete capsule) {
		User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
				(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

		Capsule capsuleEntity = capsuleService.deleteCapsule(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK).body(capsuleEntity);
	}

	@UserRole
	@GetMapping("/v1/activate_capsule")
	public ResponseEntity<String> activateCapsule(@RequestParam(value = "url", defaultValue = "") String url) {
		User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
				(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

		if (url == null || url.isEmpty()) {
			return ResponseEntity.badRequest().body("Url is empty");
		}

		HttpHeaders result = capsuleService.activateCapsule(url, user);

		if (result == null) {
			return ResponseEntity.badRequest().body("Capsule is not found");
		}

		return ResponseEntity.status(HttpStatus.OK).headers(result).body("Capsule is activated OR Need Log In");
	}

	@UserRole
	@PostMapping("/v1/update_capsule")
	public ResponseEntity<?> updateCapsule(@RequestBody CapsuleRequestUpdate capsule) {
		User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
				(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

		Capsule capsuleEntity = capsuleService.updateCapsule(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK).body(capsuleEntity);
	}

	@ModeratorRole
	@PostMapping("/v1/moderate_capsule")
	public ResponseEntity<?> moderateCapsule(@RequestBody CapsuleRequestModerate capsule) {
		User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
				(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

		Capsule capsuleEntity = capsuleService.moderateCapsule(capsule, user);

		return ResponseEntity.status(capsuleEntity == null ? HttpStatus.BAD_REQUEST : HttpStatus.OK).body(capsuleEntity);
	}

	@ModeratorRole
	@GetMapping("/v1/get_all_capsules")
	public ResponseEntity<List<Capsule>> GetAllCapsules(
			@RequestParam(value = "edited", defaultValue = "false") Boolean edited,
			@RequestParam(value = "page", defaultValue = "0") Integer page,
			@RequestParam(value = "size", defaultValue = "10") Integer size
	) {
		User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
				(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

		if (edited == null) {
			return ResponseEntity.badRequest().body(null);
		}

		List<Capsule> capsuleList = capsuleService.getAllCapsule(edited, page, size);

		return capsuleList == null ? ResponseEntity.badRequest().body(null) : ResponseEntity.ok(capsuleList);
	}
}
