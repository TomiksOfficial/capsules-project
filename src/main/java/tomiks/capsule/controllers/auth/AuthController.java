package tomiks.capsule.controllers.auth;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.UserRequestLogin;
import tomiks.capsule.service.UserService;

import java.util.Arrays;

@Slf4j
@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class AuthController {
//    private AuthenticationManager authenticationManager;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> authenticate(HttpServletRequest request, @RequestBody UserRequestLogin user) {
        try {
//            ТЩЕТНО СТРАДАЛ ТАК И НЕ ПОНЯВ В ЧЁМ СМЫСЛ ДЕЛАТЬ ЧЕРЕЗ AuthenticationManager
//            ЕСЛИ ЧЕРЕЗ request РАБОТАЕТ В ОДНУ СТРОЧКУ
//
//            P.S. Так и не понял почему через AuthenticationManager не получалось сохранить сессию
//
//            Authentication auth = authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(
//                            user.getEmail(),
//                            user.getPassword()
//                    )
//            );
//
//            if (auth.isAuthenticated()) {
//                System.out.println("AUTHENTICATED");
//                auth.getAuthorities().forEach(a -> System.out.println(a.getAuthority()));
//            }
//
//            SecurityContextHolder.getContext().setAuthentication(auth);
//
//            if (SecurityContextHolder.getContext().getAuthentication().isAuthenticated()) {
//                System.out.println("AUTHENTICATED 2");
//            }

            request.login(user.getLogin(), user.getPassword());

            return ResponseEntity.ok(userService.getUserByEmailOrUsername(user.getLogin()));
        } catch (Exception e) {

            if (request.getRemoteUser() != null) {
//                User dbUser = userService.getUserByEmailOrUsername(request.getRemoteUser());
//
//                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(dbUser, null, dbUser.getAuthorities());
//
////                UsernamePasswordAuthenticationToken auth = (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
//                auth.setDetails(SecurityContextHolder.getContext().getAuthentication().getDetails());
//
//                SecurityContextHolder.getContext().setAuthentication(auth);

                return ResponseEntity.ok(userService.getUserByEmailOrUsername(request.getRemoteUser()));
            }

            return ResponseEntity.status(400).body("BAD LOGIN");
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        SecurityContextHolder.clearContext();

        if (session != null) {
            session.invalidate();
        }

        Arrays.stream(request.getCookies()).forEach(cookie -> cookie.setMaxAge(0));

        return ResponseEntity.ok("SUCCESS LOGOUT");
    }
}
