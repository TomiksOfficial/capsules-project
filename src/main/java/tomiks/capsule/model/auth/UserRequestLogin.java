package tomiks.capsule.model.auth;

import jakarta.validation.constraints.NotNull;

public record UserRequestLogin(@NotNull String login, @NotNull String password) {
}
