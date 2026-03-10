package com.cine.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Funcion")
public class Funcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFuncion;

    @Column(name = "idPelicula", nullable = false)
    private Integer idPelicula;

    @Column(name = "idSala", nullable = false)
    private Integer idSala;

    @Column(name = "HoraInicio", nullable = false)
    private LocalDateTime horaInicio;

    @Column(name = "HoraFin", nullable = false)
    private LocalDateTime horaFin;

    public Funcion() {}

	public Integer getIdFuncion() {
		return idFuncion;
	}

	public void setIdFuncion(Integer idFuncion) {
		this.idFuncion = idFuncion;
	}

	public Integer getIdPelicula() {
		return idPelicula;
	}
	
	public void setIdPelicula(Integer idPelicula) {
		this.idPelicula = idPelicula;
	}
	
	public LocalDateTime getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(LocalDateTime horaInicio) {
		this.horaInicio = horaInicio;
	}
     
}
