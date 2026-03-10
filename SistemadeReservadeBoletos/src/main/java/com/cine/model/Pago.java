package com.cine.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Pago")
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPago;

    @Column(name = "idReserva", nullable = false, unique = true)
    private Integer idReserva;

    @Column(name = "MontoTotal", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoTotal;

    @Column(name = "FechaPago", nullable = false)
    private LocalDateTime fechaPago = LocalDateTime.now();

    @Column(name = "MetodoPago", nullable = false)
    private String metodoPago;

    public Pago() {}

    //Getters y Setters
    
    public void setIdReserva(Integer idReserva) { 
    	this.idReserva = idReserva; 
    }
    public void setMontoTotal(BigDecimal montoTotal) { 
    	this.montoTotal = montoTotal; 
    }
    public void setMetodoPago(String metodoPago) { 
    	this.metodoPago = metodoPago; 
    }
 
    
}    