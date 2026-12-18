package org.example.stylosbbapp.service;

import org.example.stylosbbapp.dto.LoginDTO;
import org.example.stylosbbapp.dto.UsuarioDTO;
import org.example.stylosbbapp.model.Usuario;
import org.example.stylosbbapp.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public UsuarioDTO registrar(Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("Ya existe una cuenta registrada con ese correo electrónico.");
        }
        if (usuario.getContrasena() == null || usuario.getContrasena().length() < 6) {
            throw new RuntimeException("La contraseña debe tener al menos 6 caracteres.");
        }

        usuario.setRol("CLIENTE");

        String passwordCifrada = passwordEncoder.encode(usuario.getContrasena());
        usuario.setContrasena(passwordCifrada);

        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return convertirADTO(usuarioGuardado);
    }

    public UsuarioDTO login(LoginDTO loginDTO) {
        Optional<Usuario> optionalUsuario = usuarioRepository.findByEmail(loginDTO.getEmail());

        if (optionalUsuario.isEmpty()) {
            throw new RuntimeException("Correo electrónico o contraseña incorrectos.");
        }

        Usuario usuario = optionalUsuario.get();

        boolean coincide = passwordEncoder.matches(loginDTO.getContrasena(), usuario.getContrasena());
        if (!coincide) {
            throw new RuntimeException("Correo electrónico o contraseña incorrectos.");
        }

        return convertirADTO(usuario);
    }

    public List<UsuarioDTO> obtenerTodos() {
        List<Usuario> listaBd = usuarioRepository.findAll();
        List<UsuarioDTO> listaDto = new ArrayList<>();
        for (Usuario u : listaBd) {
            listaDto.add(convertirADTO(u));
        }
        return listaDto;
    }

    public UsuarioDTO obtenerPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id).orElse(null);
        if (usuario != null) {
            return convertirADTO(usuario);
        }
        return null;
    }

    public boolean borrarUsuario(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private UsuarioDTO convertirADTO(Usuario u) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(u.getIdUsuario());
        dto.setNombre(u.getNombre());
        dto.setEmail(u.getEmail());
        dto.setTelefono(u.getTelefono());
        dto.setRol(u.getRol());
        return dto;
    }
}