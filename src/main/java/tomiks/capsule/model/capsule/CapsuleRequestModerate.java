package tomiks.capsule.model.capsule;

import jakarta.validation.constraints.NotNull;

public record CapsuleRequestModerate(@NotNull Long capsuleId, @NotNull String rejectionReason,
									 @NotNull Integer rejectType, @NotNull Boolean isApproved) {
}
