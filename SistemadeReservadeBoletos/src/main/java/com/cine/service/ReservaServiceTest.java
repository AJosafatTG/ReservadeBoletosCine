package com.cine.service;

import com.cine.dto.PagoRequest;
import com.cine.dto.ReserveRequest;
import com.cine.dto.ReservaResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest // Levanta el contexto completo de Spring con tu base de datos real
@Transactional  // Al terminar cada test, deshace los cambios en la BD para no ensuciarla
class ReservaServiceTest {

    // Inyectamos el servicio real
    @Autowired
    private ReservaService reservaService;

    /**
     * TEST 1: Prueba Real de Concurrencia (Usuario A vs Usuario B)
     */
    @Test
    void pruebaDeConcurrencia_DebeFallarSiAsientoEstaOcupado() {
        // 1. El Usuario 1 reserva exitosamente la butaca 2 para la función 1
        ReserveRequest requestJuan = new ReserveRequest();
        requestJuan.setIdUsuario(1);
        requestJuan.setIdFuncion(1);
        requestJuan.setIdButacas(Arrays.asList(2));

        ReservaResponse responseJuan = reservaService.crearReserva(requestJuan);
        
        // Verificamos que Juan pudo reservar
        assertEquals("PENDIENTE", responseJuan.getEstado());
        assertNotNull(responseJuan.getIdReserva());

        // 2. El Usuario 2 (María) intenta robar la misma butaca (2) en la misma función (1)
        ReserveRequest requestMaria = new ReserveRequest();
        requestMaria.setIdUsuario(2);
        requestMaria.setIdFuncion(1);
        requestMaria.setIdButacas(Arrays.asList(2));

        // 3. Verificamos que tu base de datos MySQL la bloquea y lanza la excepción
        assertThrows(DataIntegrityViolationException.class, () -> {
            reservaService.crearReserva(requestMaria);
        });
    }

    /**
     * TEST 2: Prueba Real de Pago (Patrón Strategy)
     */
    @Test
    void procesarPago_DebeFuncionarConTarjetaDeCredito() {
        // 1. Creamos una reserva previa para poder pagarla
        ReserveRequest requestReserva = new ReserveRequest();
        requestReserva.setIdUsuario(1);
        requestReserva.setIdFuncion(1);
        requestReserva.setIdButacas(Arrays.asList(3)); // Usamos la butaca 3 para variar

        ReservaResponse responseReserva = reservaService.crearReserva(requestReserva);
        Integer idReservaGenerado = responseReserva.getIdReserva();

        // 2. Preparamos el pago para esa reserva
        PagoRequest requestPago = new PagoRequest();
        requestPago.setIdReserva(idReservaGenerado);
        requestPago.setMontoTotal(new BigDecimal("150.00"));
        requestPago.setMetodoPago("CREDIT_CARD");

        // 3. Ejecutamos el pago (si no lanza error, es que funcionó)
        assertDoesNotThrow(() -> {
            reservaService.procesarPago(requestPago);
        });
    }
    
    /**
     * TEST 3: Método de pago inválido
     */
    @Test
    void procesarPago_DebeLanzarExcepcion_CuandoMetodoNoExiste() {
        // 1. Creamos una reserva fresca y PENDIENTE para que no choque con datos viejos
        ReserveRequest requestReserva = new ReserveRequest();
        requestReserva.setIdUsuario(1);
        requestReserva.setIdFuncion(1);
        requestReserva.setIdButacas(Arrays.asList(4)); // Usamos la butaca 4

        ReservaResponse responseReserva = reservaService.crearReserva(requestReserva);
        Integer idReservaGenerado = responseReserva.getIdReserva();

        // 2. Preparamos el pago con un método inventado
        PagoRequest requestPago = new PagoRequest();
        requestPago.setIdReserva(idReservaGenerado); // Usamos el ID nuevo
        requestPago.setMontoTotal(new BigDecimal("150.00"));
        requestPago.setMetodoPago("EFECTIVO_EN_OXXO"); // Método no programado

        // 3. Verificamos que ahora sí lance el error correcto
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            reservaService.procesarPago(requestPago);
        });
        
        assertEquals("Método de pago no soportado.", exception.getMessage());
    }
}