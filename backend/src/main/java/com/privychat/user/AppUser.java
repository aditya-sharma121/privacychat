package com.privychat.user;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="app_users",uniqueConstraints=@UniqueConstraint(columnNames="user_id"))
public class AppUser{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="user_id",nullable=false,unique=true,length=30) private String userId;
 @Column(name="password_hash",nullable=false) private String passwordHash;
 @Column(nullable=false,updatable=false) private Instant createdAt=Instant.now();
 protected AppUser(){} public AppUser(String userId,String passwordHash){this.userId=userId;this.passwordHash=passwordHash;}
 public Long getId(){return id;} public String getUserId(){return userId;} public String getPasswordHash(){return passwordHash;} public Instant getCreatedAt(){return createdAt;}
}