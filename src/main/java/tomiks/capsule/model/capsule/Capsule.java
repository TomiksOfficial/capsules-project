package tomiks.capsule.model.capsule;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import tomiks.capsule.model.User;

@Data
@NoArgsConstructor
@Entity
@Table(name = "capsules")
public class Capsule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(columnDefinition = "VARCHAR(4096)")
    private String content;

    private boolean moderated;
    private boolean edited = true;
    private java.sql.Date created_date;
    private java.sql.Date open_date;

    /**
     * type: 1/2/...
     */
    private int type;

    @Column(columnDefinition = "VARCHAR(1024)")
    private String url;

    /**
     * Пользователь, создавший капсулу
     */
    @ManyToOne
    private User user;

    /**
     * Пользователь, получающий капсулу
     */
    @ManyToOne
    private User target;

    public Capsule(CapsuleRequest capsuleRequest) {
        name = capsuleRequest.getName();
        content = capsuleRequest.getContent();
        moderated = false;
        created_date = new java.sql.Date(capsuleRequest.getCreated_date());
        open_date = new java.sql.Date(capsuleRequest.getOpen_date());
        type = capsuleRequest.getType();
        url = capsuleRequest.getUrl();
    }
}
