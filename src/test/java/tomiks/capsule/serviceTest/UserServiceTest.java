package tomiks.capsule.serviceTest;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.UserRequestRegister;
import tomiks.capsule.repository.RoleRepository;
import tomiks.capsule.repository.UserRepository;
import tomiks.capsule.service.UserService;

@ExtendWith({SpringExtension.class})
@SpringBootTest
class UserServiceTest {

	@MockBean
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@MockBean
	private RoleRepository roleRepository;

	@Autowired
	private UserService userService;

	@Test
	void registerUserWithValidData() {
		User user = new User("user2", "user2@example.com", passwordEncoder.encode("password"));

		Mockito.when(userRepository.findByEmailOrUsername("user2@example.com", "user2")).thenReturn(
				java.util.Optional.of(user));

		Mockito.when(userRepository.save(Mockito.any(User.class))).thenReturn(user);

		UserRequestRegister userRequest = new UserRequestRegister("user", "user@example.com", "password");
		Assertions.assertThat(userService.registerUser(userRequest)).isTrue();
	}

	@Test
	void registerUserWithInValidData() {
		User user = new User("user", "user@example.com", passwordEncoder.encode("password"));

		Mockito.when(userRepository.findByEmailOrUsername("user@example.com", "user")).thenReturn(
				java.util.Optional.of(user));

		Mockito.when(userRepository.save(Mockito.any(User.class))).thenReturn(user);

		UserRequestRegister userRequest = new UserRequestRegister("user", "user@example.com", "password");
		Assertions.assertThat(userService.registerUser(userRequest)).isFalse();
	}

	@Test
	void registerUserWithExistingEmailOrUsername() {
		Mockito.when(userRepository.findByEmailOrUsername(Mockito.anyString(), Mockito.anyString())).thenReturn(
				java.util.Optional.of(new User("user", "user@example.com", passwordEncoder.encode("password"))));

		UserRequestRegister userRequest = new UserRequestRegister("user", "user@example.com", "password");
		Assertions.assertThat(userService.registerUser(userRequest)).isFalse();
	}

	@Test
	void getUserByEmailOrUsernameWithValidEmail() {
		Mockito.when(userRepository.findByEmailOrUsername("user@example.com", "user@example.com")).thenReturn(
				java.util.Optional.of(new User("user", "user@example.com", passwordEncoder.encode("password"))));

		Assertions.assertThat(userService.getUserByEmailOrUsername("user@example.com")).isNotNull();
	}

	@Test
	void getUserByEmailOrUsernameWithValidUsername() {
		Mockito.when(userRepository.findByEmailOrUsername("user", "user")).thenReturn(
				java.util.Optional.of(new User("user", "user@example.com", passwordEncoder.encode("password"))));

		Assertions.assertThat(userService.getUserByEmailOrUsername("user")).isNotNull();
	}

	@Test
	void getUserByEmailOrUsernameWithInvalidEmailOrUsername() {
		Mockito.when(userRepository.findByEmailOrUsername("user@example.com", "user@example.com")).thenReturn(
				java.util.Optional.of(new User("user", "user@example.com", passwordEncoder.encode("password"))));

		Mockito.when(userRepository.findByEmailOrUsername("user", "user")).thenReturn(
				java.util.Optional.of(new User("user", "user@example.com", passwordEncoder.encode("password"))));

		Assertions.assertThat(userService.getUserByEmailOrUsername("invalid")).isNull();
	}

	@Test
	void loadUserByUsernameWithInvalidUsername() {
		Mockito.when(userRepository.findByEmailOrUsername(Mockito.anyString(), Mockito.anyString())).thenThrow(
				UsernameNotFoundException.class);

		Assertions.assertThatThrownBy(() -> userService.loadUserByUsername("invalid"))
				  .isInstanceOf(UsernameNotFoundException.class);
	}
}