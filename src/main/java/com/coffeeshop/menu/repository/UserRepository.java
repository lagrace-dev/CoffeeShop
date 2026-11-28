package com.coffeeshop.menu.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.coffeeshop.menu.model.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	User findByUsername(String username);
	Optional<User> findById(int id);
	void deleteById(int id);
}
