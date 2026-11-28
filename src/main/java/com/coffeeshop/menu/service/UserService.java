package com.coffeeshop.menu.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.coffeeshop.menu.model.User;

public interface UserService extends UserDetailsService {
	User registerUser(User user);

    User findByUsername(String username);
    User getUserById(int id);
    User updateUserDetails(int id, User userDetails);
    void deleteUser(int id);

    //Map<String, User> getAllUsers();
    List<User> getAllUsers();

	UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;


}
