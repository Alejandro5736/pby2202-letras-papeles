package com.minimarket.backend_security.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class CustomControllerSecurity {

    // Endpoint Público
    @GetMapping("/index_normal")
    public String indexNormal() {
        return "¡Bienvenido al sitio público de LETRAS & PAPELES! Este contenido es accesible para todos.";
    }

    // Endpoint Protegido con Respuesta Diferenciada por Usuario/Rol
    @GetMapping("/index_protegido")
    public String indexProtegido(Authentication authentication) {
        // Extrae dinámicamente el nombre de usuario de la cabecera Basic Auth
        String username = authentication.getName();
        // Extrae las autorizaciones / roles asignados
        String roles = authentication.getAuthorities().toString();
        
        // Personalización estricta del mensaje según el usuario conectado
        if (username.equals("gerente_lyp")) {
            return "🔒 [ACCESO DE ALTA SEGURIDAD - GERENCIA] Hola " + username + 
                   ". Has ingresado al panel maestro de LETRAS & PAPELES. Privilegios vigentes: " + roles;
        } else if (username.equals("empleado_lyp")) {
            return "💼 [ACCESO OPERATIVO - EMPLEADO] Hola " + username + 
                   ". Has ingresado al sistema de gestión de LETRAS & PAPELES. Privilegios vigentes: " + roles;
        } else if (username.equals("cliente_lyp")) {
            return "👤 [ACCESO CLIENTE] Hola " + username + 
                   ". Bienvenido a tu espacio seguro en LETRAS & PAPELES. Privilegios vigentes: " + roles;
        }
        
        return "¡Hola " + username + "! Has ingresado al endpoint PROTEGIDO genérico.";
    }
}