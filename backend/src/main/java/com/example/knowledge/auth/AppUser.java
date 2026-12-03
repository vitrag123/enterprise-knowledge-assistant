package com.example.knowledge.auth;
import jakarta.persistence.*;
@Entity @Table(name="app_users",uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String email;
 @Column(nullable=false) private String passwordHash;
 protected AppUser(){}
 public AppUser(String e,String p){email=e;passwordHash=p;}
 public String getEmail(){return email;} public String getPasswordHash(){return passwordHash;}
}
