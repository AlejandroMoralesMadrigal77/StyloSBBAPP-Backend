package org.example.stylosbbapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
@Table(name="usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_usuario")
    private Long idUsuario;
    @NotBlank

    private String nombre;
    @NotBlank
    @Email
    private String email;
    @NotBlank

    private String telefono;
    @Column(name = "password")
    @NotBlank
    @Size(min = 6)
    private String contrasena;
    private String rol;

}
