package com.mathias.pos.repository;

import com.mathias.pos.entity.ProductCode;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductCodeRepository extends JpaRepository<ProductCode, Long> {

    boolean existsByCode(String code);

    @EntityGraph(attributePaths = {"product", "product.productCodes"})
    Optional<ProductCode> findByCodeAndProductActiveTrue(String code);

}
