package com.example.login.controller;

import com.example.login.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {

    @Autowired
    UsuarioRepository usuarioRepository;

    @PostMapping(value = "usuario/cadastro")
    public void saveUser(Usuario user) {
        Usuario usuario = new Usuario(user.getName(), user.getEmail(), user.getPassword());
        usuario = usuarioRepository.save(usuario);
        System.out.println("Usuario salvo com sucesso");
    }

    @PostMapping(value = "login")
    public ResponseEntity<?> login(Usuario user) {
        usuarioRepository.findByEmail(user.getEmail());
        if (findUser == null) {
            return ResponseEntity.ok("Usuario nao encontrado");
        } else {
            if (findUser.getPassword() == user.getPassword()) {
                return ResponseEntity.ok("Logado com sucesso");
            } else {
                return ResponseEntity.ok("Senha incorreta");
            }
        }
    }
}
