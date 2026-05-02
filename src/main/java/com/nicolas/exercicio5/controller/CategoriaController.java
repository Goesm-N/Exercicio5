package com.nicolas.exercicio5.controller;


import com.nicolas.exercicio5.moldels.Categoria;
import com.nicolas.exercicio5.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping
    public Categoria cadastrarCategoria(@RequestBody Categoria categoria){
        return categoriaService.Criar(categoria);
    }

    @GetMapping
    public List<Categoria> Listar(){
        return categoriaService.Listar();
    }

    @GetMapping("/{id}")
    public Categoria buscarPorId(@RequestParam Long id){
        return  categoriaService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        categoriaService.deletar(id);
    }

}
