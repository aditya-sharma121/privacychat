package com.privychat;
import jakarta.validation.Valid;import io.jsonwebtoken.Jwts;import io.jsonwebtoken.security.Keys;import java.nio.charset.StandardCharsets;import java.util.Date;import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;import org.springframework.http.HttpStatus;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
private final UserRepository users;private final PasswordEncoder encoder;private final SecretKey key;
public AuthController(UserRepository users,PasswordEncoder encoder,@Value("${privychat.jwt.secret}") String secret){this.users=users;this.encoder=encoder;this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));}
@PostMapping("/signup") @ResponseStatus(HttpStatus.CREATED)
public AuthResponse signup(@Valid @RequestBody AuthRequest r){String id=r.userId().trim();if(users.existsByUserId(id))throw new IllegalArgumentException("This User ID is already taken.");users.save(new AppUser(id,encoder.encode(r.password())));return new AuthResponse("Account created successfully.",id,null);}
@PostMapping("/login")
public AuthResponse login(@Valid @RequestBody AuthRequest r){String id=r.userId().trim();AppUser u=users.findByUserId(id).orElseThrow(()->new IllegalArgumentException("Invalid User ID or password."));if(!encoder.matches(r.password(),u.getPasswordHash()))throw new IllegalArgumentException("Invalid User ID or password.");Date now=new Date();String token=Jwts.builder().subject(id).issuedAt(now).expiration(new Date(now.getTime()+86400000)).signWith(key).compact();return new AuthResponse("Login successful.",id,token);}
}
