package com.cine.service;

import com.cine.dto.PagoRequest;
import com.cine.dto.ReserveRequest;
import com.cine.dto.ReservaResponse;
import com.cine.model.Pago;
import com.cine.model.Reserva;
import com.cine.model.ReservaButaca;
import com.cine.repository.PagoRepository;
import com.cine.repository.ReservaButacaRepository;
import com.cine.repository.ReservaRepository;
import com.cine.service.payment.PagoStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ReservaButacaRepository reservaButacaRepository;
    private final PagoRepository pagoRepository;
    private final List<PagoStrategy> paymentStrategies; // Cambiamos Map por List

    @Autowired
    public ReservaService(ReservaRepository reservaRepository, 
                          ReservaButacaRepository reservaButacaRepository, 
                          PagoRepository pagoRepository,
                          List<PagoStrategy> paymentStrategies) { // Inyectamos como List
        this.reservaRepository = reservaRepository;
        this.reservaButacaRepository = reservaButacaRepository;
        this.pagoRepository = pagoRepository;
        this.paymentStrategies = paymentStrategies;
    }

    /**
     * Lógica de Reserva (Concurrencia)
     * Si el Usuario A y B eligen el mismo asiento, el 'save' de reservaButaca
     * lanzará una DataIntegrityViolationException gracias a tu índice único en SQL.
     */
    @Transactional
    public ReservaResponse crearReserva(ReserveRequest request) {
        // 1. Crear la reserva en estado PENDIENTE [cite: 1]
        Reserva reserva = new Reserva();
        reserva.setIdUsuario(request.getIdUsuario());
        reserva.setIdFuncion(request.getIdFuncion());
        reserva.setEstado("PENDIENTE"); // Estado inicial [cite: 1]
        reserva = reservaRepository.save(reserva);

        // 2. Intentar bloquear los asientos seleccionados
        for (Integer idButaca : request.getIdButacas()) {
            ReservaButaca rb = new ReservaButaca(reserva.getIdReserva(), idButaca, request.getIdFuncion());
            reservaButacaRepository.save(rb); 
            // ^ Si la butaca ya está tomada para esta función, SQL rechaza el insert y Spring lanza la excepción.
        }

        return new ReservaResponse(reserva.getIdReserva(), reserva.getEstado(), "Reserva temporal creada con éxito.");
    }

    /**
     * Procesador de Pagos (Runtime Strategy)
     */
    @Transactional
    public void procesarPago(PagoRequest request) {
        // 1. Buscar la reserva
        Reserva reserva = reservaRepository.findById(request.getIdReserva())
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        if (!reserva.getEstado().equals("PENDIENTE")) {
            throw new RuntimeException("La reserva no está pendiente de pago.");
        }

        // 2. Seleccionar la estrategia de pago en tiempo de ejecución [cite: 1]
        PagoStrategy estrategia = paymentStrategies.stream()
                .filter(p -> p.getTipoMetodo().equalsIgnoreCase(request.getMetodoPago()))
                .findFirst()
                .orElse(null);

        if (estrategia == null) {
            throw new IllegalArgumentException("Método de pago no soportado.");
        }

        // 3. Procesar el cobro
        boolean pagoExitoso = estrategia.procesarPago(request.getMontoTotal());

        if (pagoExitoso) {
            // 4. Guardar registro del pago
            Pago pago = new Pago();
            pago.setIdReserva(reserva.getIdReserva());
            pago.setMontoTotal(request.getMontoTotal());
            pago.setMetodoPago(request.getMetodoPago());
            pagoRepository.save(pago);

            // 5. Actualizar estado de la reserva y aprovechar el @Version (Optimistic Lock)
            reserva.setEstado("CONFIRMADA");
            reservaRepository.save(reserva);
        } else {
            throw new RuntimeException("El pago fue rechazado.");
        }
    }
}