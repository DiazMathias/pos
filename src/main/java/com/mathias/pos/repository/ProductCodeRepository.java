package com.mathias.pos.repository;

import com.mathias.pos.entity.ProductCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCodeRepository extends JpaRepository<ProductCode, Long> {

    boolean existsByCode(String code);

}
