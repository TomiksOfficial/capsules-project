package tomiks.capsule.model;

import jakarta.persistence.*;
import lombok.Data;
import tomiks.capsule.model.capsule.Capsule;

@Data
@Entity
@Table(name = "moderated_capsules")
public class ModerateCapsule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rejection_reason", columnDefinition = "VARCHAR(1024)")
    private String rejectionReason;

    @Column(name = "rejection_type")
    private int rejectType;

    @ManyToOne
    private User user;

    @ManyToOne
    private Capsule capsule;
}
