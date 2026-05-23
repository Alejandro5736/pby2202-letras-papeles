package com.minimarket.backend_security.security;

import com.minimarket.backend_security.service.UsuarioService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioService usuarioService;

    public CustomUserDetailsService(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String[] datos = usuarioService.obtenerCredenciales(username);

        if (datos == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }

        return User.withUsername(username)
                .password(datos[0]) // Contraseña con el {noop} correspondiente
                .roles(datos[1])    // Rol asignado (CLIENTE, EMPLEADO, GERENTE)
                .build();
    }
}