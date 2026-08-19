package com.tallerwebi.dominio.interfaz.servicio;

import com.tallerwebi.dominio.entidades.Usuario;
import com.tallerwebi.dominio.excepcion.UsuarioExistente;

public interface ServicioRegistro {
  void registraUsuario(Usuario usuario) throws UsuarioExistente;
}
