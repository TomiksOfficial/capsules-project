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

    @Column(columnDefinition = "VARCHAR(1024)")
    private String rejection_reason;
    private int reject_type;

    @ManyToOne
    private User user;

    @ManyToOne
    private Capsule capsule;
}
