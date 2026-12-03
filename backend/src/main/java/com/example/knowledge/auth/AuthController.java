package com.example.knowledge.auth;
import com.example.knowledge.security.JwtService;import jakarta.validation.Valid;import jakarta.validation.constraints.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") public class AuthController {
 private final AppUserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthController(AppUserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public record AuthRequest(@Email @NotBlank String email,@NotBlank @Size(min=8,max=72) String password){} public record AuthResponse(String token,String email){}
 @PostMapping("/register") public AuthResponse register(@Valid @RequestBody AuthRequest r){String e=r.email().trim().toLowerCase();if(users.existsByEmail(e))throw new IllegalArgumentException("Email already registered");users.save(new AppUser(e,encoder.encode(r.password())));return new AuthResponse(jwt.create(e),e);}
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody AuthRequest r){String e=r.email().trim().toLowerCase();AppUser u=users.findByEmail(e).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));if(!encoder.matches(r.password(),u.getPasswordHash()))throw new IllegalArgumentException("Invalid email or password");return new AuthResponse(jwt.create(e),e);}
}
