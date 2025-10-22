package com.example.login.entity;
import jakarta.persistence.*;

@Entity
@Table(name= "tb_usuario")
public class Usuario {

   @Id
   @GeneratedValue(strategy = GenerationType.SEQUENCE)

    private int id;
    private String email;
    @Column(unique=true)
    private String senha;
    private String nome;

    public Usuario(){

    }
    public Usuario(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;

    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
