package com.coffeeshop.menu.service;

import java.util.List;
import java.util.Optional;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.coffeeshop.menu.exceptions.BadRequestException;
import com.coffeeshop.menu.exceptions.ResourceNotFoundException;

import com.coffeeshop.menu.model.User;
import com.coffeeshop.menu.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Un seul constructeur : Spring injecte automatiquement les deux beans
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User registerUser(User user)
    {
        // Vérifie optionnellement si le username existe déjà avant d'enregistrer
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new BadRequestException("Username already Taken !");
        }
        user.setRole("USER");
    
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        return userRepository.save(user);
        
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Utilisateur non trouvé");
        }

        // Spring Security récupère le mot de passe haché et vérifie tout tout seul
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole()) 
                .build();
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    @Override 
    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }
    @Override 
    public User updateUserDetails(int id, User userDetails){
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()){
            User existingUser = optionalUser.get();
            existingUser.setUsername(userDetails.getUsername());
            if (userDetails.getPassword()!=null && !userDetails.getPassword().isEmpty()){
                existingUser.setPassword(passwordEncoder.encode(userDetails.getPassword()));
            }
            return userRepository.save(existingUser);
    }
        else{
            throw new ResourceNotFoundException("Utilisateur non trouvé pour l'ID: " + id); 

        }
}
    @Override
    public void deleteUser(int id) {
        userRepository.deleteById(id);
    } 
}