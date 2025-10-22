package com.example.login.controller;

import com.example.login.entity.Usuario;
import com.example.login.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("login")
public class UsuarioController {

    @Autowired
    UsuarioRepository usuarioRepository;

    @PostMapping(value = "usuario/cadastro")
    public void saveUser(@RequestBody Usuario user) {
        Usuario usuario = new Usuario(user.getNome(), user.getEmail(), user.getSenha());
        usuario = usuarioRepository.save(usuario);
        System.out.println("Usuario salvo com sucesso");
    }

    @PostMapping()
    public ResponseEntity<?> login(@RequestBody Usuario user) {

       Usuario findUser = usuarioRepository.findByEmail(user.getEmail());
        if (findUser == null) {
            return ResponseEntity.ok("Usuario nao encontrado");
        } else {
            if (findUser.getSenha().equals(user.getSenha())) {
                return ResponseEntity.ok("Logado com sucesso");
            } else {
                return ResponseEntity.ok("Senha incorreta");
            }
        }
    }

    @GetMapping()
    public List<Usuario> mostrar() { return usuarioRepository.findAll();}


}
