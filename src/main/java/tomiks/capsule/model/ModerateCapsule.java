package tomiks.capsule.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "moderated_capsules")
public class ModerateCapsule {
    @Id
    @GeneratedValue
    private Long id;

    @Column(columnDefinition = "VARCHAR(1024)")
    private String rejection_reason;
    private int reject_type;

    @ManyToOne
    private User user;

    @ManyToOne
    private Capsule capsule;
}
