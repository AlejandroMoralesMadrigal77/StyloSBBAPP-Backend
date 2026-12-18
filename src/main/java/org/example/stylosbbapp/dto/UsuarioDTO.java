package org.example.stylosbbapp.dto;

import lombok.Data;

@Data
public class UsuarioDTO {
    private String nombre;
    private String email;
    private String telefono;
    private Long idUsuario;
    private String rol;
}
