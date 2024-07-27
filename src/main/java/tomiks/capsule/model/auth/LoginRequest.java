package tomiks.capsule.model.auth;

import lombok.Getter;

@Getter
public class LoginRequest {
    private String username;
    private String password;
}
