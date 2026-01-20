package com.uce.logic.usercases;

import java.sql.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uce.data.entities.apis.UserEntityAPI;
import com.uce.data.entities.db.ReservaEntityDB;
import com.uce.data.repository.ReservaRepository;
import com.uce.logic.validators.RestaurantInfo;
import com.uce.logic.validators.Result;
import com.uce.logic.validators.UUIDReservers;

@Service
public class MakeReservationUserCase {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private RegisterUsuarioUserCase registerUsuarioUserCase;

    @Autowired
    private SendEmailUserCase sendEmailUserCase;

    @Autowired
    private RestaurantInfo restaurantInfo;

    public Result<ReservaEntityDB> makeReservation(
            String userId,
            String fechaReservaString,
            int numeroComensales) {

        Result<ReservaEntityDB> result = null;
        Date fechaReserva = Date.valueOf(fechaReservaString);



        // Validar disponibilidad de mesas y capacidad
        
        if (numeroComensales <= 0) {
            return Result.failure(new IllegalArgumentException("Datos inválidos"));
        }
        int mesasNecesarias = (int)Math.ceil((double)numeroComensales / restaurantInfo.comensalesPorMesa());
        long mesasOcupadas = reservaRepository.sumarMesasOcupadasPorFecha(fechaReserva);

        if (mesasOcupadas + mesasNecesarias > restaurantInfo.numeroMesas()) {
            return Result.failure(new IllegalStateException("No hay suficientes mesas disponibles para " + numeroComensales + " personas."));
        }
        long personasReservadas = reservaRepository.contarComensalesPorFechaHora(fechaReserva);
        if (personasReservadas + numeroComensales > restaurantInfo.capacidadMaxima()) {
            return Result.failure(new IllegalStateException("Capacidad del restaurante excedida"));
        }


        // Obtener información del usuario desde el microservicio de usuarios

        var userResult = registerUsuarioUserCase.execute2(userId);

        if (userResult.isFailure() || userResult.getOrNull() == null) {
            return Result.failure(new Exception("No se pudo realizar la reserva: El usuario no existe o el servicio de usuarios no responde."));
        }

        UserEntityAPI user = userResult.getOrNull();

        try {
            
            var reservaBuilder = ReservaEntityDB.builder()
                    .reservaId("RVS-" + UUIDReservers.generateRandomCode())
                    .userName(user.getName())
                    .fechaReserva(fechaReserva)
                    .estadoReserva("PENDIENTE")
                    .mesaReservada(mesasNecesarias)
                    .numeroComensales(numeroComensales);
            var reserva = reservaBuilder.build();

            // Insertar la reserva en la base de datos
            var reservaSaved = reservaRepository.save(reserva);

            // Enviar correo de confirmación
            sendEmailUserCase.enviarConfirmacion(userResult.getOrNull().getEmail(), reservaSaved.getReservaId());

            return Result.success(reservaSaved);

        } catch (Exception e) {
            return Result.failure(e);
        }
    }

}
