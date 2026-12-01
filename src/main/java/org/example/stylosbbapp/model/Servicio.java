package org.example.stylosbbapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
@Table(name="servicio")
public class Servicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_servicio")
    private Long idServicio;
    @NotBlank
    private  String nombre;
    @NotBlank
    private String descripcion;
    @DecimalMin(value="1.0")
    private double precio;
    @Column(name="duracion_min")
    private int duracionMinutos;

}
