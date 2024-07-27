package tomiks.capsule.controllers;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import tomiks.capsule.model.User;
import tomiks.capsule.model.auth.LoginRequest;

import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class AuthController {
//    private AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public ResponseEntity<String> authenticate(HttpServletRequest request, @RequestBody User user) {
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

            request.login(user.getEmail(), user.getPassword());

            return ResponseEntity.ok("SUCCESS LOGIN");
        } catch (Exception e) {
//            e.printStackTrace();
            return ResponseEntity.status(400).body("BAD LOGIN | ALREADY LOGIN");
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) throws ServletException {
        try {
            HttpSession session = request.getSession(false);
            SecurityContextHolder.clearContext();

            if (session != null) {
                session.invalidate();
            }

            Arrays.stream(request.getCookies()).forEach(cookie -> cookie.setMaxAge(0));

            return ResponseEntity.ok("SUCCESS LOGOUT");
        } catch (Exception e) {
            return ResponseEntity.status(400).body("BAD LOGOUT");
        }
    }
}
