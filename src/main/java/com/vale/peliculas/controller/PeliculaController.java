package com.vale.peliculas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vale.peliculas.model.Pelicula;
import com.vale.peliculas.service.PeliculaService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
/*manage petitions HTTP and return data*/
@RequestMapping("/api/peliculas") /*define rout base - create resource*/
public class PeliculaController {
	private final PeliculaService service;
	// dependencies
	public PeliculaController(PeliculaService service) {
		this.service = service;
	}
	
	@PostMapping
	public Mono<Pelicula> create (@RequestBody Pelicula pelicula){
		return service.create(pelicula);
	}
	
	@GetMapping
	public Flux<Pelicula> getAll(){
		return service.getAll();
	}
	@GetMapping("/{id}")
	public Mono<Pelicula> getById (@PathVariable Integer id){
		return service.getById(id);
	}
	/*path variable = extrae un valor de la URL y lo asigna
	 *a un parámetro del método.*/
	
	@PutMapping("/{id}")
	public Mono<Pelicula> update(@PathVariable Integer id, @RequestBody Pelicula pelicula) {
		return service.update(id, pelicula);
	}
	
	@DeleteMapping("/{id}")
	public Mono<Void> delete(@PathVariable Integer id){
		return service.delete(id);
	}
}
