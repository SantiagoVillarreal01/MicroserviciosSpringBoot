package com.uce.data.repository;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import com.uce.data.entities.db.ReservaEntityDB;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository
        extends JpaRepository<ReservaEntityDB, Integer> {

    @Query("SELECT r FROM ReservaEntityDB r WHERE r.reservaId = ?1")
    public Optional<ReservaEntityDB> findByReservaId(String reservaId);

    @Query("SELECT r FROM ReservaEntityDB r")
    public List<ReservaEntityDB> findAllPaging(Pageable pageable);


    @Query("SELECT COALESCE(SUM(r.numeroComensales), 0) FROM ReservaEntityDB r WHERE r.fechaReserva = :fecha AND r.estadoReserva != 'CANCELADA'")
    long contarComensalesPorFechaHora(@Param("fecha") Date fecha);


    @Query("SELECT COALESCE(SUM(r.mesaReservada), 0) FROM ReservaEntityDB r WHERE r.fechaReserva = :fecha AND r.estadoReserva != 'CANCELADA'")
    long sumarMesasOcupadasPorFecha(@Param("fecha") Date fecha);
}
