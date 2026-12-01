package org.example.stylosbbapp.service;

import org.example.stylosbbapp.repository.ServicioRepository;
import org.springframework.stereotype.Service;

@Service
public class ServicioService {
    private ServicioRepository servicioRepository;
    public ServicioService(ServicioRepository servicioRepository){

        this.servicioRepository= servicioRepository;
    }
}
