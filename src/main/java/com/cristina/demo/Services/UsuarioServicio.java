package com.cristina.demo.Services;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.cristina.demo.Models.LoginUsuario;
import com.cristina.demo.Models.Usuario;
import com.cristina.demo.Repositories.UsuarioRepositorio;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    // Registrar usuario
    public Usuario registrar(Usuario usuario) {

        String hashPassword = BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt());
        usuario.setPassword(hashPassword);

        return usuarioRepositorio.save(usuario);
    }

    // Buscar usuario por nombre
    public Usuario encontrarPorNombreUsuario(String nombreUsuario) {

        return usuarioRepositorio.findByNombreUsuario(nombreUsuario).orElse(null);
    }

    // Validar registro
    public BindingResult validarRegistro(BindingResult resultado, Usuario usuario) {

        if (usuarioRepositorio.findByNombreUsuario(usuario.getNombreUsuario()).isPresent()) {

            resultado.rejectValue(
                    "nombreUsuario",
                    "Existe",
                    "Ese nombre de usuario ya existe");
        }

        if (!usuario.getPassword().equals(usuario.getConfirmacionPassword())) {

            resultado.rejectValue(
                    "confirmacionPassword",
                    "NoCoincide",
                    "Las contraseñas deben coincidir");
        }

        return resultado;
    }

    // Validar login
    public BindingResult validarLogin(BindingResult resultado, LoginUsuario loginUsuario) {

        Usuario usuarioExistente = encontrarPorNombreUsuario(loginUsuario.getNombreUsuario());

        if (usuarioExistente == null) {

            resultado.rejectValue(
                    "nombreUsuario",
                    "Missing",
                    "Usuario o contraseña incorrectos");

        } else if (!BCrypt.checkpw(loginUsuario.getPassword(),
                                   usuarioExistente.getPassword())) {

            resultado.rejectValue(
                    "password",
                    "Incorrecta",
                    "Usuario o contraseña incorrectos");
        }

        return resultado;
    }

}
