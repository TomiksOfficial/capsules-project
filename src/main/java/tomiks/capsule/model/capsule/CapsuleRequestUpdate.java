package tomiks.capsule.model.capsule;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CapsuleRequestUpdate(@NotNull Long capsuleId, @NotNull String content, @NotNull Long openDate,
								   @NotBlank String name) {
}
