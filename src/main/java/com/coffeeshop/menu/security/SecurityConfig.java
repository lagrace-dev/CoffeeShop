package com.coffeeshop.menu.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) 
			throws Exception{
		http
			.csrf(csrf -> csrf.disable())
			.authorizeHttpRequests(auth -> auth
					.requestMatchers("/", "/login","/register","/css/**", "/js/**","/images/**" ).permitAll()
					.requestMatchers("/admin/**").hasRole("ADMIN") // Only ADMIN can access /admin/*
					.requestMatchers("/user/**").hasRole("USER") // Only USER can access /user/*
					.requestMatchers("/api/users/**").hasRole("ADMIN")
					.requestMatchers("/api/**").authenticated()
					.requestMatchers("/index.html").hasRole("ADMIN")
					.anyRequest().authenticated()
					)
			.formLogin(form -> form
	                .loginPage("/login")             // Indique l'URL de ta page de login personnalisée
	                .loginProcessingUrl("/login")    // L'URL où le formulaire envoie les données (POST)
	                .defaultSuccessUrl("/products/list", true) // Où rediriger après une connexion réussie
	                .permitAll()
	            )
			.logout(logout -> logout
	                .logoutUrl("/logout")
	                .logoutSuccessUrl("/login?logout")
	                .permitAll()
	            )
			.httpBasic(Customizer.withDefaults());
		return http.build();
		
			}

}
