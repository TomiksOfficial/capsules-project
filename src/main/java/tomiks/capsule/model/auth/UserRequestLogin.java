package tomiks.capsule.model.auth;

import lombok.Getter;

@Getter
public final class UserRequestLogin {
    private String login;
    private String password;
}
