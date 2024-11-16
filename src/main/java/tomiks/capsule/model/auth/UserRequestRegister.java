package tomiks.capsule.model.auth;

import jakarta.validation.constraints.NotBlank;

public record UserRequestRegister(@NotBlank String username, @NotBlank String email, @NotBlank String password) {
}
