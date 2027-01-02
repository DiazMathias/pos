package com.mathias.pos.service;

import com.mathias.pos.dto.CreateProductRequest;
import com.mathias.pos.dto.ProductResponse;
import com.mathias.pos.dto.UpdateProductRequest;

import java.util.List;

public interface IProductService {

    ProductResponse create(CreateProductRequest productRequest);

    List<ProductResponse> findAll();

    ProductResponse findByCode(String code);

    ProductResponse update(Long id, UpdateProductRequest productRequest);

    void activateById(Long id);

    void deactivateById(Long id);

}
