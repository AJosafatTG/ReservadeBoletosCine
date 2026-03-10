package com.cine.service.payment;

import java.math.BigDecimal;

public interface PagoStrategy {
    // Retorna el nombre del método ("CREDIT_CARD") para mapearlo en la configuración
    String getTipoMetodo();
    
    // Simula la lógica de cobro
    boolean procesarPago(BigDecimal monto);
    
}