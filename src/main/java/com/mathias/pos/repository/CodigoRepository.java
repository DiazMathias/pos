package com.mathias.pos.repository;

import com.mathias.pos.entity.Codigo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodigoRepository extends JpaRepository<Codigo, Long> {

    boolean existsByCodigo(String codigo);

}
