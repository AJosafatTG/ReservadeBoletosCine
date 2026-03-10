package com.cine.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Reserva_Butaca")
@IdClass(ReservaButacaId.class) // <--- Vinculamos la llave compuesta
public class ReservaButaca {

    @Id // Parte 1 de la llave primaria
    @Column(name = "idReserva", nullable = false)
    private Integer idReserva;

    @Id // Parte 2 de la llave primaria
    @Column(name = "idButaca", nullable = false)
    private Integer idButaca;

    @Column(name = "idFuncion", nullable = false)
    private Integer idFuncion;

    public ReservaButaca() {}

    public ReservaButaca(Integer idReserva, Integer idButaca, Integer idFuncion) {
        this.idReserva = idReserva;
        this.idButaca = idButaca;
        this.idFuncion = idFuncion;
    }

    // Getters y Setters
    public Integer getIdReserva() { return idReserva; }
    public void setIdReserva(Integer idReserva) { this.idReserva = idReserva; }
    
    public Integer getIdButaca() { return idButaca; }
    public void setIdButaca(Integer idButaca) { this.idButaca = idButaca; }
    
    public Integer getIdFuncion() { return idFuncion; }
    public void setIdFuncion(Integer idFuncion) { this.idFuncion = idFuncion; }
}


    
