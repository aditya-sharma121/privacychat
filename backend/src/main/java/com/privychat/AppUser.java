package com.privychat;
import jakarta.persistence.*;
@Entity @Table(name="app_users",uniqueConstraints=@UniqueConstraint(columnNames="user_id"))
public class AppUser {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(name="user_id",nullable=false,unique=true,length=30) private String userId;
@Column(name="password_hash",nullable=false) private String passwordHash;
protected AppUser(){}
public AppUser(String userId,String passwordHash){this.userId=userId;this.passwordHash=passwordHash;}
public String getUserId(){return userId;} public String getPasswordHash(){return passwordHash;}
}