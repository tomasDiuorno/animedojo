package com.tallerwebi.dominio.entidades;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Usuario {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nombreCompleto;
  private String username;
  private String email;
  private String password;
  private String confirmPassword;
  private String rol;
  private Boolean activo = false;

  public void activar() {
    activo = true;
  }
}
