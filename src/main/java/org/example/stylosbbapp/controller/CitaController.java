package org.example.stylosbbapp.controller;

import org.example.stylosbbapp.service.CitaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/citas")
public class CitaController {
    private CitaService citaService;
    public CitaController(CitaService citaService){

        this.citaService = citaService;
    }
}
