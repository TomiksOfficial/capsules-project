package tomiks.capsule.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import tomiks.capsule.model.auth.Role;

import java.sql.Date;
import java.util.*;

@Data
@Entity
@Table(name = "customers")
@EqualsAndHashCode(exclude = {"roles"})
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Column(unique = true)
    private String email;

/*
    Предполагал вручную хранить название роли и в будущем проверять по ENUM или т.п.
    но нашёл вариант получше

    private String role;
*/

    private int count_capsule = 0;
    private boolean blocked = false;
    private Date registration_date = new Date(System.currentTimeMillis());

    @Column(unique = true, columnDefinition = "VARCHAR(256)")
    @UuidGenerator
    private String api_key;

    private Date last_login_date = null;

    @ManyToMany(fetch = FetchType.EAGER, cascade = { CascadeType.MERGE, CascadeType.PERSIST })
    @JoinTable(
            name = "customers_roles_connector",
            joinColumns = @JoinColumn(name = "customer_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles;

    @Override
    public boolean isAccountNonLocked() {
        return !isBlocked();
    }

    @Override
    public boolean isEnabled() {
        return !isBlocked();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return getRoles();
    }
}
