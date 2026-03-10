package com.cine.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Pelicula")
public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPelicula;

    @Column(nullable = false, length = 100)
    private String Titulo;

    @Column(nullable = false)
    private Integer DuracionMinutos;

    @Column(columnDefinition = "TEXT")
    private String Sinopsis;

    public Pelicula() {}
    
    //Getters y Setters

	public Integer getIdPelicula() {
		return idPelicula;
	}

	public void setIdPelicula(Integer idPelicula) {
		this.idPelicula = idPelicula;
	}

	public String getTitulo() {
		return Titulo;
	}

	public void setTitulo(String titulo) {
		Titulo = titulo;
	}

	public Integer getDuracionMinutos() {
		return DuracionMinutos;
	}

	public void setDuracionMinutos(Integer duracionMinutos) {
		DuracionMinutos = duracionMinutos;
	}

	public String getSinopsis() {
		return Sinopsis;
	}

	public void setSinopsis(String sinopsis) {
		Sinopsis = sinopsis;
	}

    
}