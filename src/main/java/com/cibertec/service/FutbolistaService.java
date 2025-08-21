package com.cibertec.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.cibertec.model.Futbolista;
import com.cibertec.repository.FutbolistaRepository;

@Service
public class FutbolistaService {
	//BANER MURGA GUIMARAY

	@Autowired
	private FutbolistaRepository futbolistaRepository;
	
	public ResponseEntity<List<Futbolista>> ListaFutbolista() {
		
		//AQUI ESTA LISTANDO TODOS LOS DATOS QUE EXISTAN A NIVEL DE BD
		List<Futbolista> futbolistas = futbolistaRepository.findAll();
		
		if( futbolistas.isEmpty() ){
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(futbolistas);
		}
		
	}
	
	public ResponseEntity<Optional<Futbolista>> ListaFutbolistaPorID(Long id){
		
		Optional<Futbolista> futbolista = futbolistaRepository.findById(id);
		
		if( futbolista.isPresent() ) {
			return ResponseEntity.ok().body(futbolista);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	
	public ResponseEntity<Futbolista> AgregarFutbolista(Futbolista futbolista){
		try {
			futbolistaRepository.save(futbolista);
			return ResponseEntity.ok(futbolista);
		} catch (Exception e) {
			System.out.println("Ocurrio algo inesperado, error: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}		
	}
	
	public ResponseEntity<Futbolista> ActualizarFutbolista(Futbolista futbolista, Long id){
		Optional<Futbolista> futbolistaBuscada = futbolistaRepository.findById(id);
		
		if( futbolistaBuscada.isPresent() ) {
			Futbolista fut = futbolistaBuscada.get();
			fut.setNombre(futbolista.getNombre());
			fut.setApellido(futbolista.getApellido());
			fut.setDisponible(futbolista.getDisponible());
			fut.setEdad(futbolista.getEdad());
			fut.setGenero(futbolista.getGenero());
			
			try {
				futbolistaRepository.save(fut);
				return ResponseEntity.ok(fut);
			} catch (Exception e) {
				System.out.println("Ocurrio algo inesperado, error: " + e.getMessage());
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
			}	
			
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	
	public ResponseEntity<?> EliminarFutbolista(Long id){
		Optional<Futbolista> futbolista = futbolistaRepository.findById(id);
		
		if( futbolista.isPresent() ) {
			Futbolista fut = futbolista.get();
			
			try {
				futbolistaRepository.delete(fut);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			} catch (Exception e) {
				System.out.println("Ocurrio algo inesperado, error: " + e.getMessage());
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
			}
			
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	
}
