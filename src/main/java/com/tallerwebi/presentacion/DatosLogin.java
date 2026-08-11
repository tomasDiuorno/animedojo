package com.tallerwebi.presentacion;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DatosLogin {

  private String email;
  private String password;

  public DatosLogin() {}

  public DatosLogin(String email, String password) {
    this.email = email;
    this.password = password;
  }
}
