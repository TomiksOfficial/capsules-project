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

    @Column(name = "created_date")
    private java.sql.Date createdDate;

    @Column(name = "open_date")
    private java.sql.Date openDate;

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
        createdDate = new java.sql.Date(capsuleRequest.getCreatedDate());
        openDate = new java.sql.Date(capsuleRequest.getOpenDate());
        type = capsuleRequest.getType();
        url = capsuleRequest.getUrl();
    }
}
