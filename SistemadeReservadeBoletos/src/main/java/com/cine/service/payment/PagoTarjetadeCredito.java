package com.cine.service.payment;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class PagoTarjetadeCredito implements PagoStrategy {

    @Override
    public String getTipoMetodo() {
        return "CREDIT_CARD";
    }

    @Override
    public boolean procesarPago(BigDecimal monto) {
        // Aquí iría la integración con un gateway real (Mastercard, Visa, etc.)
        System.out.println("Procesando pago de $" + monto + " con Tarjeta de Crédito.");
        return true; // Realizamos un pago exitoso
    }
}