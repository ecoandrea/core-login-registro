package com.cristina.demo.Models;

import jakarta.validation.constraints.NotBlank;

public class LoginUsuario {
    @NotBlank(message = "Ingrese el nombre de usuario")
    private String nombreUsuario;

    @NotBlank(message = "Ingrese la contraseña")
    private String password;

    public LoginUsuario() {
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
