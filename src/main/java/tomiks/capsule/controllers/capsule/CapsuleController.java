package tomiks.capsule.controllers.capsule;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.config.roles.UserRole;
import tomiks.capsule.model.User;
import tomiks.capsule.model.capsule.Capsule;
import tomiks.capsule.model.capsule.CapsuleRequest;
import tomiks.capsule.model.capsule.CapsuleRequestDelete;
import tomiks.capsule.service.CapsuleService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class CapsuleController {
    private CapsuleService capsuleService;

    @UserRole
    @PostMapping("/v1/create_capsule")
    public ResponseEntity<Capsule> CreateCapsule(@RequestBody CapsuleRequest capsule) {
        User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
                (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

        return ResponseEntity.ok(capsuleService.createCapsule(capsule, user));
    }

    @UserRole
    @GetMapping("/v1/get_capsules")
    public ResponseEntity<List<Capsule>> GetCapsules(@RequestParam(value = "self", defaultValue = "false") Boolean self) {
        User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
                (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

        return self ? ResponseEntity.ok(capsuleService.getSelfCapsules(user)) : ResponseEntity.ok(capsuleService.getSendCapsules(user));
    }

    @UserRole
    @PostMapping("/v1/delete_capsule")
    public ResponseEntity<Capsule> DeleteCapsule(@RequestBody CapsuleRequestDelete capsule) {
        User user = SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User ?
                (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal() : null;

        return ResponseEntity.ok(capsuleService.deleteCapsule(capsule, user));
    }
}
