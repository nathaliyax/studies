package com.example.login.controller;

import com.example.login.entity.Usuario;
import com.example.login.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
public class UsuarioController {

    @Autowired
    UsuarioRepository usuarioRepository;

    @PostMapping(value = "usuario/cadastro")
    public void saveUser(@RequestBody Usuario user) {
        Usuario usuario = new Usuario(user.getNome(), user.getEmail(), user.getSenha());
        usuario = usuarioRepository.save(usuario);
        System.out.println("Usuario salvo com sucesso");
    }

    @PostMapping(value = "usuario/login")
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
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
    @GetMapping(value = "{id}")
    public Optional<Usuario> usuarioPorId(@PathVariable int id) {
    return usuarioRepository.findById(id);
    }
    @DeleteMapping(value = "{id}")
    public ResponseEntity<Void> deletePorId(@PathVariable int id) {
        usuarioRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }


}
