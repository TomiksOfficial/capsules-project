package tomiks.capsule.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void getUserByEmailOrUsername() {
        Assertions.assertThat(userService.getUserByEmailOrUsername("t@t")).isNotNull();
        Assertions.assertThat(userService.getUserByEmailOrUsername("ф@t")).isNull();
    }
}