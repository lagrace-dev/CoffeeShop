package com.coffeeshop.menu.controller;

import org.springframework.web.bind.annotation.RestController;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.coffeeshop.menu.service.UserService;
import com.coffeeshop.menu.model.User;
import org.springframework.http.ResponseEntity;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "*")
@RestController 
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

   // @Autowired 
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @SuppressWarnings ({"null"})
    @PostMapping 
    public ResponseEntity<EntityModel<User>> createUser(@Valid @RequestBody User user){
        User savedUser = userService.registerUser(user);

        EntityModel<User> resource = EntityModel.of(savedUser,
                linkTo(methodOn(UserController.class).getUserById(savedUser.getId())).withSelfRel(),
                linkTo(methodOn(UserController.class).getAllUsers()).withRel("users"));
        return ResponseEntity.status(HttpStatus.CREATED).body(resource);
    }
    @SuppressWarnings({"null"})
    @GetMapping 
    public ResponseEntity<CollectionModel<EntityModel<User>>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<EntityModel<User>> userModels = users.stream()
                .map(user -> EntityModel.of(user,
                        linkTo(methodOn(UserController.class).getUserById(user.getId())).withSelfRel(),
                        linkTo(methodOn(UserController.class).getAllUsers()).withRel("users")))
                .toList();
        return ResponseEntity.ok(CollectionModel.of(userModels, linkTo(methodOn(UserController.class).getAllUsers()).withSelfRel()));
    }
    @SuppressWarnings({"null"})
    @GetMapping ("/{id}")
    public ResponseEntity<EntityModel<User>> getUserById(@PathVariable int id){
        User user = this.userService.getUserById(id);
        if (user != null) {
            EntityModel<User> resource = EntityModel.of(user,
                    linkTo(methodOn(UserController.class).getUserById(id)).withSelfRel(),
                    linkTo(methodOn(UserController.class).getAllUsers()).withRel("users"));
            return ResponseEntity.ok(resource);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping ("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable int id, @Valid  @RequestBody User userDetails) {
        User updatedUser = userService.updateUserDetails(id, userDetails);
        if (updatedUser != null) {
            return ResponseEntity.ok(updatedUser);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
}
}  