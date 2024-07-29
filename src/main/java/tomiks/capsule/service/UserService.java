package tomiks.capsule.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.Role;
import tomiks.capsule.model.auth.UserRequestRegister;
import tomiks.capsule.repository.RoleRepository;
import tomiks.capsule.repository.UserRepository;

import java.util.Collections;

@Service
public class UserService implements UserDetailsService {

    /*

    Мне не нравится внедрение зависимостей полем, но столкнулся с проблемой в файле SecurityConfig.java

     */

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RoleRepository roleRepository;

    public boolean registerUser(UserRequestRegister user) {

        if (userRepository.findByEmailOrUsername(user.getEmail(), user.getUsername()).isPresent()) {
            return false;
        }

        User newUser = new User();
        newUser.setUsername(user.getUsername());
        newUser.setEmail(user.getEmail());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));

        newUser.setRoles(Collections.singleton(roleRepository.findRoleByName("ROLE_USER").orElse(new Role("ROLE_USER"))));
//        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(newUser);

        return true;
    }

    public User getUserByEmailOrUsername(String login) {
        return userRepository.findByEmailOrUsername(login, login).orElse(null);
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return userRepository.findByEmailOrUsername(login, login).orElseThrow(() -> new UsernameNotFoundException(login));
    }

}
