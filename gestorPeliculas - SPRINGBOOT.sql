create database gestorPeliculas;
use gestorPeliculas;
create table peliculas (
	id int primary key auto_increment,
    titulo varchar(100)not null,
    genero varchar(50)not null);
    
select * from peliculas;