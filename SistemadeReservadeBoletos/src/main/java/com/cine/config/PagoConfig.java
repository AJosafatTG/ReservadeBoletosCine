package com.cine.config;

import com.cine.service.payment.PagoStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Configuration
public class PagoConfig {

    /**
     * Crea un mapa de estrategias de pago disponibles.
     * La llave es el nombre del método ("PAYPAL", "CREDIT_CARD").
     */
    @Bean
    public Map<Object, PagoStrategy> paymentStrategies(List<PagoStrategy> strategies) {
        return strategies.stream()
            .collect(Collectors.toMap(
                strategy -> strategy.getTipoMetodo().toUpperCase(),
                Function.identity()
            ));
    }
}