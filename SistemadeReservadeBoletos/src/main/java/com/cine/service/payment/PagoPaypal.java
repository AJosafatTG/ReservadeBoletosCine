package com.cine.service.payment;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class PagoPaypal implements PagoStrategy {

    @Override
    public String getTipoMetodo() {
        return "PAYPAL";
    }

    @Override
    public boolean procesarPago(BigDecimal monto) {
        // Lógica de redirección o API de PayPal
        System.out.println("Procesando pago de $" + monto + " a través de PayPal.");
        return true;
    }
}
