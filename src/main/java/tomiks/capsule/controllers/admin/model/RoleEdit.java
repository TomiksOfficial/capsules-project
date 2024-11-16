package tomiks.capsule.controllers.admin.model;

import jakarta.validation.constraints.NotNull;

public record RoleEdit(@NotNull String roleName, @NotNull String emailTarget) {
}

