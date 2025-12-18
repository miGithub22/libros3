package com.curso.applibros.infrastructure.adapter.in.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.curso.applibros.application.port.in.LibroInputPort;
import com.curso.applibros.domain.model.Libro;

@RestController
@RequestMapping("api/libros")
public class LibroController {
	
	private final LibroInputPort useCase;

	public LibroController(LibroInputPort useCase) {
		this.useCase = useCase;
	}
	@GetMapping()
	public ResponseEntity<List<Libro>> findAll(){
		return ResponseEntity.ok(useCase.getAll());
	}
	@GetMapping("/{isbn}")
	public ResponseEntity<Libro> findByIsbn(@PathVariable int isbn){
		return ResponseEntity.ok(useCase.getByIsbn(isbn));
	}
	@PostMapping
	public ResponseEntity<Void> agregar(@RequestBody Libro libro){
		useCase.create(libro);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	@PutMapping
	public ResponseEntity<Void> actualizar(@RequestBody Libro libro){
		useCase.update(libro);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	@DeleteMapping("/{isbn}")
	public ResponseEntity<List<Libro>> delete(@PathVariable int isbn){
		return ResponseEntity.ok(useCase.delete(isbn));
	}
}












