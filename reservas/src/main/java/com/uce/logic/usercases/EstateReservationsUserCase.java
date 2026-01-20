package com.uce.logic.usercases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.controllers.converters.EntityConvertes;
import com.uce.controllers.data.ReservaUI;
import com.uce.data.repository.ReservaRepository;
import com.uce.logic.validators.Result;

@Service
public class EstateReservationsUserCase {

    @Autowired
    private ReservaRepository repoReserva;

    public Result<ReservaUI> calcelReservation(String reservaId) {
        Result<ReservaUI> result = null;
        try {
            var reservaCancelada = repoReserva.findByReservaId(reservaId).orElseThrow(() -> new Exception("Reserva no encontrada"));
            reservaCancelada.setEstadoReserva("CANCELADA");
            repoReserva.save(reservaCancelada);
            var reservaUI = EntityConvertes.ReservationEntityToUI(reservaCancelada);
            result = Result.success(reservaUI);
        } catch (Exception e) {
            result = Result.failure(e);
        }
        return result;
    }

    public Result<ReservaUI> completeReservation(String reservaId) {
        Result<ReservaUI> result = null;
        try {
            var reservaComplete = repoReserva.findByReservaId(reservaId).orElseThrow(() -> new Exception("Reserva no encontrada"));
            reservaComplete.setEstadoReserva("COMPLETADA");
            reservaComplete.setMesaReservada(1);
            repoReserva.save(reservaComplete);
            var reservaUI = EntityConvertes.ReservationEntityToUI(reservaComplete);
            result = Result.success(reservaUI);
        } catch (Exception e) {
            result = Result.failure(e);
        }
        return result;
    }

    

}
