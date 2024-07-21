package tomiks.capsule.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "customers")
public class User {
    @Id
    @GeneratedValue
    private Long id;
    private String username;
    private String password;
    private String email;
    private String role;
    private int count_capsule;
    private boolean blocked = false;
    private java.sql.Date registration_date;

    @Column(columnDefinition = "VARCHAR(512)")
    private String api_key;

    private java.sql.Date last_login_date;
}
