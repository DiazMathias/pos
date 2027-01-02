package com.mathias.pos.service;

import com.mathias.pos.dto.ProductRequest;
import com.mathias.pos.dto.ProductResponse;

import java.util.List;

public interface IProductService {

    ProductResponse create(ProductRequest productRequest);

    List<ProductResponse> findAll();

    ProductResponse findByCode(String code);

    ProductResponse update(Long id, ProductRequest productRequest);

    void activateById(Long id);

    void deactivateById(Long id);

}
