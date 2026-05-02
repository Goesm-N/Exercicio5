package com.nicolas.exercicio5.repository;

import com.nicolas.exercicio5.moldels.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
