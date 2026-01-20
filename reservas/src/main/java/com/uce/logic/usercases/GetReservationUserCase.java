package com.uce.logic.usercases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.controllers.converters.EntityConvertes;
import com.uce.controllers.data.ReservaUI;
import com.uce.data.repository.ReservaRepository;
import com.uce.logic.validators.Result;

@Service
public class GetReservationUserCase {

    @Autowired
    private ReservaRepository reservaRepository;

    public Result<ReservaUI> invoke(String reservaId) {
        Result<ReservaUI> result = null;
        try {
            var reservas = reservaRepository.findByReservaId(reservaId).orElseThrow(() -> new Exception("Reserva no encontrada"));
            var reservaUI = EntityConvertes.ReservationEntityToUI(reservas);
            result = Result.success(reservaUI);
        } catch (Exception e) {
            result = Result.failure(e);
        }
        return result;
    }

}
