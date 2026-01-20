package com.uce.controllers.converters;

import com.uce.controllers.data.ReservaUI;
import com.uce.data.entities.db.ReservaEntityDB;

public class EntityConvertes {

    public static ReservaUI ReservationEntityToUI(ReservaEntityDB reservaEntity) {
        return new ReservaUI(
                reservaEntity.getReservaId(),
                reservaEntity.getUserName(),
                reservaEntity.getFechaReserva(),
                reservaEntity.getEstadoReserva(),
                reservaEntity.getMesaReservada(),
                reservaEntity.getNumeroComensales());
    }
}
