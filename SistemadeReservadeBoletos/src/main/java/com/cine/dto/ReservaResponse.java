package com.cine.dto;

public class ReservaResponse {
    
    private Integer idReserva;
    private String estado;
    private String mensaje;

    public ReservaResponse() {}

    public ReservaResponse(Integer idReserva, String estado, String mensaje) {
        this.idReserva = idReserva;
        this.estado = estado;
        this.mensaje = mensaje;
    }

    // Getters y Setters
    public Integer getIdReserva() { 
    	return idReserva; 
    }
    
    public void setIdReserva(Integer idReserva) { 
    	this.idReserva = idReserva; 
    }
    
    public String getEstado() { 
    	return estado; 
    }
    
    public void setEstado(String estado) { 
    	this.estado = estado;
    }
    
    public String getMensaje() { 
    	return mensaje; 
    }
    
    public void setMensaje(String mensaje) { 
    	this.mensaje = mensaje; 
    }
}