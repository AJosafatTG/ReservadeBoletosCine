package com.cine.repository;

import com.cine.model.ReservaButaca;
import com.cine.model.ReservaButacaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaButacaRepository extends JpaRepository<ReservaButaca, ReservaButacaId> {

    // Usamos @Query para decirle explícitamente a Hibernate qué buscar,
    // evitando el error de parseo con la palabra "Id".
    @Query("SELECT r FROM ReservaButaca r WHERE r.idFuncion = :idFuncion")
    List<ReservaButaca> findByIdFuncion(@Param("idFuncion") Integer idFuncion);
}