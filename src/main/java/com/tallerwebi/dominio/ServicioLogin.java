package com.tallerwebi.dominio;

import com.tallerwebi.dominio.entidades.Usuario;

public interface ServicioLogin {
  Usuario consultarUsuario(String email, String password);
}
