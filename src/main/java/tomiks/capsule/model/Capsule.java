package tomiks.capsule.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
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
    private java.sql.Date created_date;
    private java.sql.Date open_date;
    private int type;

    @Column(columnDefinition = "VARCHAR(1024)")
    private String url;

    @ManyToOne
    private User user;

    @OneToOne
    private User target;
}
