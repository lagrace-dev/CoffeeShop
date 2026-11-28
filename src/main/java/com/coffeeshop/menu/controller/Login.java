package com.coffeeshop.menu.controller;

//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.coffeeshop.menu.model.User;
//import com.coffeeshop.menu.service.UserService;

@Controller
public class Login {

    //@Autowired
    //private UserService userService;

    //@Autowired
   // private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String showLoginForm(Model model) {
    	model.addAttribute("user", new User());
    	return "Login";}

    //@PostMapping("/login")
    //public String processLogin(
      //      @ModelAttribute("user") User user,
        //    Model model) 
    //{
    	//User foundUser =userService.findByUsername(user.getUsername());
    	//if (foundUser == null) {
    		//model.addAttribute("error","Username not found");
    		//return "Login";
        //}
    	//boolean validPassword =passwordEncoder.matches(
    		//	user.getPassword(),foundUser.getPassword());
    	//if (validPassword) {
	//return "redirect:/products/list";
      //  }
    	//model.addAttribute("error","Invalid password");
    	//return "Login";
    //}
}
