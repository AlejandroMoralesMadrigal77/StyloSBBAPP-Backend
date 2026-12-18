package org.example.stylosbbapp.service;

import org.example.stylosbbapp.dto.ServicioDTO;
import org.example.stylosbbapp.model.Servicio;
import org.example.stylosbbapp.repository.ServicioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioService(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    public List<ServicioDTO> obtenerTodos() {
        List<Servicio> listaBd = servicioRepository.findAll();
        List<ServicioDTO> listaDto = new ArrayList<>();
        for (Servicio s : listaBd) {
            listaDto.add(convertirADTO(s));
        }
        return listaDto;
    }

    public ServicioDTO obtenerPorId(Long id) {
        Servicio servicio = servicioRepository.findById(id).orElse(null);
        if (servicio != null) {
            return convertirADTO(servicio);
        }
        return null;
    }

    public ServicioDTO guardarServicio(Servicio servicio) {
        Servicio servicioGuardado = servicioRepository.save(servicio);
        return convertirADTO(servicioGuardado);
    }

    public ServicioDTO actualizarServicio(Long id, Servicio nuevoServicio) {
        Servicio servicio = servicioRepository.findById(id).orElse(null);
        if (servicio != null) {
            servicio.setNombre(nuevoServicio.getNombre());
            servicio.setDescripcion(nuevoServicio.getDescripcion());
            servicio.setPrecio(nuevoServicio.getPrecio());
            servicio.setDuracionMinutos(nuevoServicio.getDuracionMinutos());

            Servicio servicioGuardado = servicioRepository.save(servicio);
            return convertirADTO(servicioGuardado);
        }
        return null;
    }

    public boolean borrarServicio(Long id) {
        if (servicioRepository.existsById(id)) {
            servicioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private ServicioDTO convertirADTO(Servicio s) {
        ServicioDTO dto = new ServicioDTO();
        dto.setIdServicio(s.getIdServicio());
        dto.setNombre(s.getNombre());
        dto.setDescripcion(s.getDescripcion());
        dto.setPrecio(s.getPrecio());
        dto.setDuracionMinutos(s.getDuracionMinutos());
        return dto;
    }
}