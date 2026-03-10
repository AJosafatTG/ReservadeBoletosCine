package com.cine.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class ReserveRequest {

    @NotNull(message = "El idUsuario es obligatorio")
    private Integer idUsuario;

    @NotNull(message = "El idFuncion es obligatorio")
    private Integer idFuncion;

    @NotEmpty(message = "Debe enviar al menos un idButaca")
    private List<Integer> idButacas;

    public ReserveRequest() {}

    // Getters y Setters
    public Integer getIdUsuario() { 
    	return idUsuario; 
    }
    
    public void setIdUsuario(Integer idUsuario) { 
    	this.idUsuario = idUsuario; 
    }
    
    public Integer getIdFuncion() { 
    	return idFuncion; 
    }
    
    public void setIdFuncion(Integer idFuncion) { 
    	this.idFuncion = idFuncion; 
    }
    
    public List<Integer> getIdButacas() { 
    	return idButacas; 
    }
    
    public void setIdButacas(List<Integer> idButacas) { 
    	this.idButacas = idButacas; 
    }
}