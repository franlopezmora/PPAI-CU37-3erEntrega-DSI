package ar.edu.ppai.cu37.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LoginController {

    private static final String DEMO_USER = "admin";
    private static final String DEMO_PASS = "admin";
    public static final String DEMO_TOKEN = "demo-token";

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.getOrDefault("username", "");
        String password = body.getOrDefault("password", "");
        if (DEMO_USER.equals(username) && DEMO_PASS.equals(password)) {
            return ResponseEntity.ok(Map.of("token", DEMO_TOKEN));
        }
        return ResponseEntity.status(401).body(Map.of("error", "Credenciales inválidas"));
    }
}


