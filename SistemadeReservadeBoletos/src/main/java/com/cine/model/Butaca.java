package com.cine.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Butaca")
public class Butaca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idButaca")
    private Integer idButaca;

    @Column(name = "idSala", nullable = false)
    private Integer idSala;

    @Column(name = "Fila", nullable = false, length = 5)
    private String fila;

    @Column(name = "Numero", nullable = false)
    private Integer numero;

    public Butaca() {}
    
    // Getters y Setters

    public Integer getIdButaca() { 
    	return idButaca; 
    }
    public void setIdButaca(Integer idButaca) { 
    	this.idButaca = idButaca; 
    }
    public String getFila() { 
    	return fila; 
    }
    public void setFila(String fila) { 
    	this.fila = fila; 
    }
    public Integer getNumero() { 
    	return numero; 
    }
    public void setNumero(Integer numero) { 
    	this.numero = numero; 
    }

}