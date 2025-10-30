package com.example.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("Produto")
public class ProdutoController {

    @Autowired
    ProdutoRepository ProdutoRepository;

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarId(@PathVariable int id){
    }
}
