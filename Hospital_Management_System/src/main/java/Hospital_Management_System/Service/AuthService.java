package Hospital_Management_System.Service;



import Hospital_Management_System.DTO.AuthRequest;
import Hospital_Management_System.Entity.Role;
import Hospital_Management_System.Entity.User;
import Hospital_Management_System.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public String registerUser(AuthRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "User already exists";
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ADMIN)
                .build();

        userRepository.save(user);

        return "User registered successfully";
    }

    public String loginUser(AuthRequest request) {
        return "JWT Implementation Pending";
    }

    public boolean authenticate(String email, String password) {

        return userRepository.findByEmail(email)
                .map(user -> passwordEncoder.matches(password, user.getPassword()))
                .orElse(false);
    }
}