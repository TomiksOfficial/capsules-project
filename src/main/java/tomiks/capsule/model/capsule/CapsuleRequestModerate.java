package tomiks.capsule.model.capsule;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CapsuleRequestModerate {
    private Long capsuleId;
    private String rejectionReason;
    private int rejectType;
    private boolean isApproved;
}
