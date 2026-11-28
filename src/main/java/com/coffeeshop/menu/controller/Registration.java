package com.coffeeshop.menu.controller;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.coffeeshop.menu.model.User;
import com.coffeeshop.menu.service.UserService;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/register")

public class Registration {

	// @Autowired
	// private UserService userService;
    private final UserService userService;
    // @Autowired
    public Registration(UserService userService) {
        this.userService = userService;
    }

	@GetMapping
	public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "Registration";}
	
	@PostMapping
	 public String registerUser(@ Valid @ModelAttribute("user") User user,
     BindingResult bindingResult, Model model) {
       
        // 1. Si le formulaire contient des erreurs de validation (ex: taille du mot de passe)
    if (bindingResult.hasErrors()) {
        return "Registration"; // On réaffiche le formulaire avec les erreurs
    }
        try {
            userService.registerUser(user);  // Attempt to register the user using the service
            model.addAttribute("message", "Registration successful! Please login.");
            return "redirect:/login";
        } catch (Exception e) {
        	e.printStackTrace();
            model.addAttribute("error", "An error occurred during registration."+ e.getMessage());
            return "Registration";  // Redirects back to registration page with a generic error
        }
    }
}
