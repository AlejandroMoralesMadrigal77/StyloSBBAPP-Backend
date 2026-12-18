package org.example.stylosbbapp.dto;

import lombok.Data;

@Data
public class ServicioDTO {
    private  String nombre;
    private String descripcion;
    private double precio;
    private int duracionMinutos;
    private Long idServicio;

}
