package com.curso.applibros.application.port.in;

import java.util.List;

import com.curso.applibros.domain.model.Libro;

public interface LibroInputPort {
	List<Libro> getAll();
	Libro getByIsbn(int isbn);
	void create(Libro libro);
	void update(Libro libro);
	List<Libro> delete(int isbn);
}
