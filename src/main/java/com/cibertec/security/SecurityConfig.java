package com.cibertec.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	//BANER MURGA GUIMARAY

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception{
		return config.getAuthenticationManager();
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		http
	    .csrf(csrf -> csrf.disable())
	    .authorizeHttpRequests(auth -> auth
	        .requestMatchers("/api/futbolistas").permitAll() // solo esta ruta pública
	        .anyRequest().authenticated()                   // todo lo demás, protegido
	    )
	    .httpBasic();
		
		return http.build();
	}
	

	
	/*//METODO PARA ENCRYPTAR Y VER EL PASSWORD
	public static void main(String[] args) {
		System.out.println("Password: " +new BCryptPasswordEncoder().encode("baner") );
	}*/
	
	
	
	
}
