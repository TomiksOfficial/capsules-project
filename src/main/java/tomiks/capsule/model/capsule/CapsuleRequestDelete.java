package tomiks.capsule.model.capsule;

import jakarta.validation.constraints.NotNull;

public record CapsuleRequestDelete(@NotNull Long capsuleId) {
}
