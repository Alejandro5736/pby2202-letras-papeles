package com.minimarket.backend_security.repository;

import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.Map;

@Repository
public class UsuarioRepository {

    private final Map<String, String[]> usuariosDB = new HashMap<>();

    public UsuarioRepository() {
        // Estructura: Nombre de usuario -> { Contraseña Limpia, Rol }
        usuariosDB.put("cliente_lyp", new String[]{"cliente123", "CLIENTE"});
        usuariosDB.put("empleado_lyp", new String[]{"empleado123", "EMPLEADO"});
        usuariosDB.put("gerente_lyp", new String[]{"G3r3nt3_S3gur0_2026!", "GERENTE"});
    }

    public String[] buscarPorUsername(String username) {
        return usuariosDB.get(username);
    }
}