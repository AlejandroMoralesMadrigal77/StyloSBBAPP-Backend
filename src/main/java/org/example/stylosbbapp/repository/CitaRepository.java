package org.example.stylosbbapp.repository;


import org.example.stylosbbapp.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita,Long>{
    List<Cita> findCitaByFecha(LocalDate fecha);

    boolean existsByFechaAndHora(LocalDate fecha, LocalTime hora);
    List<Cita> findByUsuarioIdUsuario(Long idUsuario);
   List<Cita> findByUsuarioIdUsuarioOrderByFechaAscHoraAsc(Long idUsuario);
}
