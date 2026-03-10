package com.cine.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class PagoRequest {

    @NotNull(message = "El idReserva es obligatorio")
    private Integer idReserva;

    @NotNull(message = "El monto total es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0")
    private BigDecimal montoTotal;

    @NotBlank(message = "El método de pago es obligatorio")
    private String metodoPago; // Metodo de pago obligatorio: "CREDIT_CARD", "PAYPAL"

    public PagoRequest() {}

    // Getters y Setters
    public Integer getIdReserva() { 
    	return idReserva; 
    }
    
    public void setIdReserva(Integer idReserva) { 
    	this.idReserva = idReserva; 
    }
    
    public BigDecimal getMontoTotal() { 
    	return montoTotal; 
    }
    
    public void setMontoTotal(BigDecimal montoTotal) { 
    	this.montoTotal = montoTotal; 
    }
    
    public String getMetodoPago() { 
    	return metodoPago; 
    }
    
    public void setMetodoPago(String metodoPago) { 
    	this.metodoPago = metodoPago; 
    }
}