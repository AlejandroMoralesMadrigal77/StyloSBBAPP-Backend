package org.example.stylosbbapp.service;

import org.example.stylosbbapp.dto.CitaDTO;
import org.example.stylosbbapp.model.Cita;
import org.example.stylosbbapp.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CitaService {

    private final CitaRepository citaRepository;

    public CitaService(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    public List<CitaDTO> obtenerTodas() {
        List<Cita> listaBd = citaRepository.findAll();
        List<CitaDTO> listaDto = new ArrayList<>();
        for (Cita c : listaBd) {
            listaDto.add(convertirADTO(c));
        }
        return listaDto;
    }

    public CitaDTO obtenerPorId(Long id) {
        Cita cita = citaRepository.findById(id).orElse(null);
        if (cita != null) {
            return convertirADTO(cita);
        }
        return null;
    }

    public List<CitaDTO> obtenerPorFecha(LocalDate fecha) {
        List<Cita> listaBd = citaRepository.findCitaByFecha(fecha);
        List<CitaDTO> listaDto = new ArrayList<>();
        for (Cita c : listaBd) {
            listaDto.add(convertirADTO(c));
        }
        return listaDto;
    }

    public List<CitaDTO> obtenerPorUsuario(Long idUsuario) {
        List<Cita> listaBd = citaRepository.findByUsuarioIdUsuarioOrderByFechaAscHoraAsc(idUsuario);
        List<CitaDTO> listaDto = new ArrayList<>();
        for (Cita c : listaBd) {
            listaDto.add(convertirADTO(c));
        }
        return listaDto;
    }

    public CitaDTO guardarCita(Cita cita) {
        if (cita.getFecha() != null && cita.getFecha().isBefore(LocalDate.now())) {
            throw new RuntimeException("No se puede reservar una cita en una fecha pasada.");
        }
        if (citaRepository.existsByFechaAndHora(cita.getFecha(), cita.getHora())) {
            throw new RuntimeException("Esa hora ya está ocupada.");
        }
        if (cita.getEstado() == null || cita.getEstado().isBlank()) {
            cita.setEstado("PENDIENTE");
        }

        Cita citaGuardada = citaRepository.save(cita);
        return convertirADTO(citaGuardada);
    }

    public CitaDTO actualizarCita(Long id, Cita nuevaCita) {
        Cita cita = citaRepository.findById(id).orElse(null);
        if (cita != null) {
            cita.setFecha(nuevaCita.getFecha());
            cita.setHora(nuevaCita.getHora());
            cita.setEstado(nuevaCita.getEstado());

            Cita citaGuardada = citaRepository.save(cita);
            return convertirADTO(citaGuardada);
        }
        return null;
    }

    public boolean borrarCita(Long id) {
        if (citaRepository.existsById(id)) {
            citaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private CitaDTO convertirADTO(Cita c) {
        CitaDTO dto = new CitaDTO();
        dto.setIdCita(c.getIdCita());
        dto.setFecha(c.getFecha());
        dto.setHora(c.getHora());
        dto.setEstado(c.getEstado());

        if (c.getUsuario() != null) {
            dto.setIdUsuario(c.getUsuario().getIdUsuario());
            dto.setNombreUsuario(c.getUsuario().getNombre());
        }
        if (c.getServicio() != null) {
            dto.setIdServicio(c.getServicio().getIdServicio());
            dto.setNombreServicio(c.getServicio().getNombre());
        }
        return dto;
    }
}