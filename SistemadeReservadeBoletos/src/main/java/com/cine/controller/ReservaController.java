package com.cine.controller;



import com.cine.dto.PagoRequest;
import com.cine.dto.ReserveRequest;
import com.cine.dto.ReservaResponse;
import com.cine.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/reserva")
public class ReservaController {

    private final ReservaService reservaService;

    @Autowired
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    /**
     * Reservar asientos temporalmente (Bloqueo)
     * POST /reserva/reserve
     */
    @PostMapping("/reserve")
    public ResponseEntity<ReservaResponse> reservarAsientos(@Valid @RequestBody ReserveRequest request) {
        // La lógica de concurrencia y validación del SQL ocurre dentro del servicio
        ReservaResponse response = reservaService.crearReserva(request);
        
        // Retorna HTTP 201 Created según la especificación
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Finalizar la reserva pagando
     * POST /reserva/pago
     */
    @PostMapping("/pago")
    public ResponseEntity<String> pagarReserva(@Valid @RequestBody PagoRequest request) {
        try {
            // El servicio elegirá el método de pago en tiempo de ejecución (Patrón Strategy)
            reservaService.procesarPago(request);
            
            return ResponseEntity.ok("Pago procesado y compra confirmada exitosamente."); // HTTP 200
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage()); // HTTP 400 si el método de pago no existe
        } catch (RuntimeException e) {
            // HTTP 402 Payment Required u otro error de lógica de negocio
            return ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED).body(e.getMessage());
        }
    }
}