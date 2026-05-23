package com.minimarket.backend_security.service;

import com.minimarket.backend_security.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public String[] obtenerCredenciales(String username) {
        return usuarioRepository.buscarPorUsername(username);
    }
}