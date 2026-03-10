package com.cine.repository;

import com.cine.model.Funcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FuncionRepository extends JpaRepository<Funcion, Integer> {
    // Busca todas las funciones vinculadas a una película específica
    List<Funcion> findByIdPelicula(Integer idPelicula);
}