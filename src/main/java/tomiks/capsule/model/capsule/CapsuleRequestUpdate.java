package tomiks.capsule.model.capsule;

import jakarta.validation.constraints.NotNull;

public record CapsuleRequestUpdate(@NotNull Long capsuleId, @NotNull String content) {
}
