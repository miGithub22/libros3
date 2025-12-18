package com.curso.applibros.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.curso.applibros.application.port.in.LibroInputPort;
import com.curso.applibros.application.port.out.LibroRepositoryPort;
import com.curso.applibros.domain.model.Libro;

@Service
public class LibroService implements LibroInputPort {
	private final LibroRepositoryPort repository;	
	
	public LibroService(LibroRepositoryPort repository) {
		this.repository = repository;
	}

	@Override
	public List<Libro> getAll() {
		return repository.findAll();
	}

	@Override
	public Libro getByIsbn(int isbn) {
		return repository.findByIsbn(isbn);
	}

	@Override
	public void create(Libro libro) {
		repository.create(libro);
	}

	@Override
	public void update(Libro libro) {
		repository.save(libro);

	}

	@Override
	public List<Libro> delete(int isbn) {
		return repository.deleteByIsbn(isbn);
	}

}
