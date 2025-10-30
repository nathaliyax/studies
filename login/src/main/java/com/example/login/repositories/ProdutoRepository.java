package com.example.login.repositories;

import com.example.login.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {
    public Produto findByNome(String nome);
    public double findByPreco(double preco);
    public int findByQuantidade(int quantidade);
}
