package tomiks.capsule.model.auth;

import lombok.Getter;

@Getter
public class UserRequestRegister {
    private String username;
    private String email;
    private String password;
}
