package org.example.stylosbbapp.service;

import org.example.stylosbbapp.dto.CitaDTO;
import org.example.stylosbbapp.model.Cita;
import org.example.stylosbbapp.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CitaService {
    private CitaRepository citaRepository;
    public CitaService(CitaRepository citaRepository){

        this.citaRepository = citaRepository;
    }
    public List<CitaDTO> obtenerTodas(){
        List<Cita> lBd = citaRepository.findAll();
        List<CitaDTO> ldto= new ArrayList<>();
        for(Cita c: lBd){
            CitaDTO dto = new CitaDTO();
            dto.setFecha(c.getFecha());
            dto.setHora(c.getHora());
            dto.setEstado(c.getEstado());
ldto.add(dto);

        }


        return ldto;



    }
    public CitaDTO obtenerPorId(Long id){
        Cita cita = citaRepository.findById(id).orElse(null);
        CitaDTO dto = new CitaDTO();
        if(cita!=null){
            dto.setFecha(cita.getFecha());
            dto.setHora(cita.getHora());
            dto.setEstado(cita.getEstado());


        }
        return dto;


    }
    public List<CitaDTO> obtenerPorFecha(LocalDate fecha){
        List<Cita> lista = citaRepository.findCitaByFecha(fecha);
        List<CitaDTO> lDto = new ArrayList<>();
        for(Cita c: lista){
            CitaDTO dto = new CitaDTO();
            dto.setFecha(c.getFecha());
            dto.setHora(c.getHora());
            dto.setEstado(c.getEstado());
            lDto.add(dto);


        }

return lDto;
    }
    public List<CitaDTO> obtenerPorHora(LocalTime hora){
        List<Cita> lista = citaRepository.findByHora(hora);
        List<CitaDTO> lDto = new ArrayList<>();
        for(Cita c: lista){
            CitaDTO dto = new CitaDTO();
            dto.setFecha(c.getFecha());
            dto.setHora(c.getHora());
            dto.setEstado(c.getEstado());
            lDto.add(dto);


        }

        return lDto;
    }
    public CitaDTO guardarCita(Cita cita){

Cita citaGuardada = citaRepository.save(cita);
CitaDTO dto = new CitaDTO();
dto.setEstado(citaGuardada.getEstado());
dto.setFecha(citaGuardada.getFecha());
dto.setHora(citaGuardada.getHora());
return dto;

    }
    public CitaDTO actualizarCita(Long id,Cita nuevaCita){
        Cita cita = citaRepository.findById(id).orElse(null);
        if(cita!=null){
            cita.setFecha(nuevaCita.getFecha());
            cita.setHora(nuevaCita.getHora());
            cita.setEstado(nuevaCita.getEstado());

            Cita citaGuardada = citaRepository.save(cita);

            CitaDTO dto= new CitaDTO();
            dto.setFecha(cita.getFecha());
            dto.setHora(cita.getHora());
            dto.setEstado(cita.getEstado());
            return dto;

        }

return null;

    }
    public boolean borrarCita(Long id){
       if(citaRepository.existsById(id)){
           citaRepository.deleteById(id);
           return true;


       }
return false;

    }

}
