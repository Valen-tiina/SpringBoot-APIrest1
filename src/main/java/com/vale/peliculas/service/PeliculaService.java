package com.vale.peliculas.service;

import org.springframework.stereotype.Service;

import com.vale.peliculas.model.Pelicula;
import com.vale.peliculas.repository.PeliculaRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PeliculaService {
	private final PeliculaRepository repository;
	
	public PeliculaService(PeliculaRepository repository) {
		this.repository = repository;
	}
	
	public Mono<Pelicula> create(Pelicula pelicula){
		return repository.save(pelicula);
	}
	
	public Flux<Pelicula> getAll(){
		return repository.findAll();
	}
	
	public Mono<Pelicula> getById(Integer id){
		return repository.findById(id);
	}
	
	public Mono<Pelicula> update(Integer id, Pelicula newData){
		return  repository.findById(id)
				.flatMap(existing -> repository.save(new Pelicula(
						id, newData.titulo(), newData.genero())));
	}
	
	public Mono<Void> delete(Integer id){
		return repository.deleteById(id);
	}
}
