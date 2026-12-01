package org.example.stylosbbapp.controller;

import org.example.stylosbbapp.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/servicios")
public class ServicioController {
    private ServicioService servicioService;
    public ServicioController(ServicioService servicioService){
        this.servicioService=servicioService;
    }
}
