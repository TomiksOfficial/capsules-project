package tomiks.capsule.model.auth;

import jakarta.validation.constraints.NotNull;

public record UserRequestRegister(@NotNull String username, @NotNull String email, @NotNull String password) {
}
