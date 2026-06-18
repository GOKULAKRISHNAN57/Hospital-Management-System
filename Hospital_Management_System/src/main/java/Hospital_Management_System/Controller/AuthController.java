package Hospital_Management_System.Controller;

import Hospital_Management_System.DTO.AuthRequest;
import Hospital_Management_System.DTO.AuthResponse;
import Hospital_Management_System.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(
            @RequestBody AuthRequest request) {

        String message = authService.registerUser(request);

        return AuthResponse.builder()
                .message(message)
                .build();
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        String response = authService.loginUser(request);

        return AuthResponse.builder().message(response).build();
    }
}