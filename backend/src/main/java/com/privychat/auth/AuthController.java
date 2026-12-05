package com.privychat.auth;
import jakarta.validation.Valid;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") public class AuthController{
 private final AuthService service;public AuthController(AuthService service){this.service=service;}
 @PostMapping("/signup") @ResponseStatus(HttpStatus.CREATED) public AuthResponse signup(@Valid @RequestBody AuthRequest req){return service.signup(req);}
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody AuthRequest req){return service.login(req);}
}