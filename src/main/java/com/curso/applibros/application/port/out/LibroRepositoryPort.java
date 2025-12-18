package com.curso.applibros.application.port.out;

import java.util.List;

import com.curso.applibros.domain.model.Libro;

public interface LibroRepositoryPort {

		List<Libro> findAll();
		Libro findByIsbn(int isbn);
		void create(Libro libro);
		void save(Libro libro); 
		List<Libro> deleteByIsbn(int isbn);
}
