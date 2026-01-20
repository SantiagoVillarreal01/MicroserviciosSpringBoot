package com.uce.logic.usercases;

import java.sql.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.controllers.converters.EntityConvertes;
import com.uce.controllers.data.ReservaUI;
import com.uce.data.repository.ReservaRepository;
import com.uce.logic.validators.Result;

@Service
public class ModifyReservationCase {

    @Autowired
    private ReservaRepository repoReserva;

    //Servicio para modificar una reserva existente
    public Result<ReservaUI> modifyReservation(String reservaId, String newUserName, 
        Date newDate, String newState, int newMesaReservada, int newPeopleCount) {
        Result<ReservaUI> result = null;

        try{
            var reserva = repoReserva.findByReservaId(reservaId).orElseThrow(() -> new Exception("Reserva no encontrada"));
            reserva.setUserName(newUserName);
            reserva.setFechaReserva(newDate);
            reserva.setEstadoReserva(newState);
            reserva.setMesaReservada(newMesaReservada);
            reserva.setNumeroComensales(newPeopleCount);
            repoReserva.save(reserva);
            var reservaUI = EntityConvertes.ReservationEntityToUI(reserva);
            result = Result.success(reservaUI);
        }catch(Exception e){
        result = Result.failure(e);
    }
    return result;

    }

}
