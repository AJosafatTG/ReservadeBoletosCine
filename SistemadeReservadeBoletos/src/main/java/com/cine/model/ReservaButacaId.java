package com.cine.model;


import java.io.Serializable;
import java.util.Objects;

public class ReservaButacaId implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer idReserva;
    private Integer idButaca;

    public ReservaButacaId() {}

    public ReservaButacaId(Integer idReserva, Integer idButaca) {
        this.idReserva = idReserva;
        this.idButaca = idButaca;
    }

    // JPA exige que las llaves compuestas tengan equals y hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReservaButacaId that = (ReservaButacaId) o;
        return Objects.equals(idReserva, that.idReserva) &&
               Objects.equals(idButaca, that.idButaca);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idReserva, idButaca);
    }

    // Getters y Setters
    public Integer getIdReserva() { return idReserva; }
    public void setIdReserva(Integer idReserva) { this.idReserva = idReserva; }
    public Integer getIdButaca() { return idButaca; }
    public void setIdButaca(Integer idButaca) { this.idButaca = idButaca; }
}