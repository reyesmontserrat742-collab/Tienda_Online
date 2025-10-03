/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ipn.upiit.Tienda_Online.config;

import com.ipn.upiit.Tienda_Online.model.Usuario;
import com.ipn.upiit.Tienda_Online.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner initUsers(UsuarioRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (!repo.existsByUsername("Montse")) {
                Usuario u = new Usuario();
                u.setUsername("Montse"); u.setNombre("Montse");
                u.setPassword(encoder.encode("tacos25")); u.setRol("USER");
                repo.save(u);
            }
            if (!repo.existsByUsername("Abi")) {
                Usuario u = new Usuario();
                u.setUsername("Abi"); u.setNombre("Abi");
                u.setPassword(encoder.encode("tacos25")); u.setRol("USER");
                repo.save(u);
            }
        };
    }
}

