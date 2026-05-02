package com.nicolas.exercicio5.service;

import com.nicolas.exercicio5.moldels.Categoria;
import com.nicolas.exercicio5.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Categoria Criar(Categoria Categoria) { // POST
        return categoriaRepository.save(Categoria);
    }

    public List<Categoria> Listar() { // GET - ALL
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(long id) { // GET - ID
        return categoriaRepository.findById(id).orElse(null);
    }

    public void deletar(long id) {
        categoriaRepository.deleteById(id);
    }

}
