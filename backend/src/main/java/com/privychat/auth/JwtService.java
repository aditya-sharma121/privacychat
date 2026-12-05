package com.privychat.auth;
import io.jsonwebtoken.Jwts;import io.jsonwebtoken.security.Keys;import java.nio.charset.StandardCharsets;import java.util.Date;import javax.crypto.SecretKey;import org.springframework.beans.factory.annotation.Value;import org.springframework.stereotype.Service;
@Service public class JwtService{
 private final SecretKey key;private final long expirationMs;
 public JwtService(@Value("${privychat.jwt.secret}") String secret,@Value("${privychat.jwt.expiration-ms}") long expirationMs){key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));this.expirationMs=expirationMs;}
 public String generateToken(String userId){Date now=new Date();return Jwts.builder().subject(userId).issuedAt(now).expiration(new Date(now.getTime()+expirationMs)).signWith(key).compact();}
}