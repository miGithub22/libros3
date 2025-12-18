package com.curso.applibros.infrastructure.adapter.out.memory;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.curso.applibros.application.port.out.LibroRepositoryPort;
import com.curso.applibros.domain.model.Libro;

//@Component
@Repository
public class InMemoryLibroRepository implements LibroRepositoryPort {

	private final List<Libro> libros= new ArrayList<>();
	
	public InMemoryLibroRepository() {
		libros.add(new Libro(11,"titulo11","tematica11"));
		libros.add(new Libro(22,"titulo22","tematica22"));
		libros.add(new Libro(33,"titulo33","tematica33"));
	}
	
	@Override
	public List<Libro> findAll() {
		return libros;
	}

	@Override
	public Libro findByIsbn(int isbn) {
		return libros.stream()
				.filter(l->l.getIsbn()==isbn)
				.findFirst()
				.orElse(null);
	}

	@Override
	public void create(Libro libro) {
		libros.add(libro);
	}

	@Override
	public void save(Libro libro) {
		libros.removeIf(l->l.getIsbn()==libro.getIsbn());
		libros.add(libro);

	}

	@Override
	public List<Libro> deleteByIsbn(int isbn) {
		libros.removeIf(l->l.getIsbn()==isbn);
		return libros;
	}

}
