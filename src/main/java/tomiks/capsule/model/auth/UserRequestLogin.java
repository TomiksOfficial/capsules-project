package tomiks.capsule.model.auth;

import jakarta.validation.constraints.NotBlank;

public record UserRequestLogin(@NotBlank String login, @NotBlank String password) {
}
