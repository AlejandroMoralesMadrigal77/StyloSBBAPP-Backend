package org.example.stylosbbapp.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CitaDTO {
    private LocalDate fecha;
    private LocalTime hora;
    private String estado;
}
