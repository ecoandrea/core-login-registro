package com.cristina.demo.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.cristina.demo.Models.LoginUsuario;
import com.cristina.demo.Models.Usuario;
import com.cristina.demo.Services.UsuarioServicio;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    // Mostrar formulario
    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("usuario", new Usuario());
        model.addAttribute("loginUsuario", new LoginUsuario());

        return "index.jsp";
    }

    // Registro
    @PostMapping("/procesa/registro")
    public String registrar(
            @Valid @ModelAttribute("usuario") Usuario usuario,
            BindingResult validaciones,
            Model model,
            HttpSession sesion) {

        model.addAttribute("loginUsuario", new LoginUsuario());

        usuarioServicio.validarRegistro(validaciones, usuario);

        if (validaciones.hasErrors()) {
            return "index.jsp";
        }

        Usuario usuarioGuardado = usuarioServicio.registrar(usuario);

        sesion.setAttribute("usuarioLogueado", usuarioGuardado);

        return "redirect:/inicio";
    }

    // Login
    @PostMapping("/procesa/login")
    public String login(
            @Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
            BindingResult validaciones,
            Model model, HttpSession sesion) {

        model.addAttribute("usuario", new Usuario());

        usuarioServicio.validarLogin(validaciones, loginUsuario);

        if (validaciones.hasErrors()) {
            return "index.jsp";
        }
        

        Usuario usuario = usuarioServicio.encontrarPorNombreUsuario(loginUsuario.getNombreUsuario());

        sesion.setAttribute("usuarioLogueado", usuario);

        return "redirect:/inicio";
    }

    // Inicio
    @GetMapping("/inicio")
    public String inicio(HttpSession session) {

        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/";
        }

        return "inicio.jsp";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
}



















