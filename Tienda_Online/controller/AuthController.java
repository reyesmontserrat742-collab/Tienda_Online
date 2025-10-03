/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ipn.upiit.Tienda_Online.controller;

import com.ipn.upiit.Tienda_Online.dto.RegistroDTO;
import com.ipn.upiit.Tienda_Online.model.Usuario;
import com.ipn.upiit.Tienda_Online.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
public class AuthController {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder encoder;

    public AuthController(UsuarioRepository usuarioRepo, PasswordEncoder encoder) {
        this.usuarioRepo = usuarioRepo;
        this.encoder = encoder;
    }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/perfil")
    public String perfil(Authentication auth, Model model) {
        model.addAttribute("usuario", auth.getName());
        usuarioRepo.findByUsername(auth.getName())
                   .ifPresent(u -> model.addAttribute("nombre", u.getNombre()));
        return "perfil";
    }

    // ----- Registro -----
    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("form", new RegistroDTO());
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@Valid @ModelAttribute("form") RegistroDTO form,
                             BindingResult br,
                             Model model) {

        if (br.hasErrors()) return "register";

        if (!form.getPassword().equals(form.getPassword2())) {
            model.addAttribute("error", "Las contraseñas no coinciden.");
            return "register";
        }
        if (usuarioRepo.existsByUsername(form.getUsername())) {
            model.addAttribute("error", "El usuario ya existe.");
            return "register";
        }

        Usuario u = new Usuario();
        u.setUsername(form.getUsername());
        u.setNombre(form.getNombre());
        u.setPassword(encoder.encode(form.getPassword())); // guardamos hash
        u.setRol("USER");
        usuarioRepo.save(u);

        return "redirect:/login?registered";
    }
}
