package com.coffeeshop.menu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name= "Users")
public class User {
	//alice,user, Alice23. username,user,User1. admin, admin,Admin1. pat, admin, diamant
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private int id;
	
	@Column(unique=true, nullable=false)
	@NotNull(message="username is required")
    @Size(min=2, max=50, message="username must be between 2 and 50 characters")
	private String username;
	@NotNull(message="Password is required")
    @Size(min=5, message="password must have at least 5 characters")
	@Pattern(
        regexp = "^(?=.*[0-9]).*$", 
        message = "Password must contain at least one number "
    )
	@Pattern (
		regexp = "^(?=.*[A-Z]).*$", 
		message = "Password must contain at least one one uppercase letter"
	)
	private String password;
	
	@NotNull(message="role is required")
	private String role;
	
	public User(String username, String password, String role) {
		this.username = username;
		this.password = password;
		this.role = role;
	}
	public User () {
		
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
}
