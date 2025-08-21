package com.cibertec.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.cibertec.repository.UsuarioRepository;

@Service
public class UsuarioService implements UserDetailsService{

	//BANER MURGA GUIMARAY
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		return usuarioRepository.findByUsername(username)
				.map( user -> new User(
						user.getUsername(),
						user.getPassword(),
						Collections.singleton(new SimpleGrantedAuthority(user.getRol()))
						))
				.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
				 
	}

}
