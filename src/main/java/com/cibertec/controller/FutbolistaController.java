package com.cibertec.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cibertec.model.Futbolista;
import com.cibertec.service.FutbolistaService;
import com.cibertec.service.UsuarioService;

@RestController
@RequestMapping("/api/futbolistas")
public class FutbolistaController {
	//BANER MURGA GUIMARAY
	@Autowired
	private FutbolistaService service;
	
	
	
	@GetMapping
	public ResponseEntity<List<Futbolista>> ListarFutbolistas() {
		return service.ListaFutbolista();
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Optional<Futbolista>> ListarFutbolistaPorID(@PathVariable Long id) {
		return service.ListaFutbolistaPorID(id);
	}
	
	@PostMapping
	public ResponseEntity<Futbolista> AgregarFutbolista(@RequestBody Futbolista futbolista){
		return service.AgregarFutbolista(futbolista);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Futbolista> ActualizarFutbolista(@RequestBody Futbolista futbolista, @PathVariable Long id ){
		return service.ActualizarFutbolista(futbolista, id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> EliminarFutbolista(@PathVariable Long id) {
		return service.EliminarFutbolista(id);
	}
	
}
