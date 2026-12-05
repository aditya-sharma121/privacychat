package com.privychat.auth;
import com.privychat.user.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service public class AuthService{
 private final UserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 @Transactional public AuthResponse signup(AuthRequest req){String id=req.userId().trim();if(users.existsByUserId(id))throw new IllegalArgumentException("This User ID is already taken.");users.save(new AppUser(id,encoder.encode(req.password())));return new AuthResponse("Account created successfully.",id,null);}
 @Transactional(readOnly=true) public AuthResponse login(AuthRequest req){String id=req.userId().trim();AppUser user=users.findByUserId(id).orElseThrow(()->new IllegalArgumentException("Invalid User ID or password."));if(!encoder.matches(req.password(),user.getPasswordHash()))throw new IllegalArgumentException("Invalid User ID or password.");return new AuthResponse("Login successful.",id,jwt.generateToken(id));}
}