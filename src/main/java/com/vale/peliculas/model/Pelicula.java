package com.vale.peliculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("peliculas")
public record Pelicula(
		@Id int id, /*this @ means primary key*/
		String titulo,
		String genero) 
{}