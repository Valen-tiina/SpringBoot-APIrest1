package com.vale.peliculas.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.vale.peliculas.model.Pelicula;

@Repository
public interface PeliculaRepository 
extends ReactiveCrudRepository<Pelicula, Integer>{

}
