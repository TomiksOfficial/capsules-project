package tomiks.capsule.services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.Role;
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
//    @Autowired
//    private RoleRepository roleRepository;

    public boolean registerUser(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent())
        {
            return false;
        }

//        Role role = new Role();
//        role.setName("ROLE_USER");

//        roleRepository.save(role);

        user.setRoles(Collections.singleton(roleRepository.findRoleByName("ROLE_USER").orElse(new Role("ROLE_USER"))));
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        return true;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
    }

}
