package com.mathias.pos.mapper;

import com.mathias.pos.dto.ProductRequest;
import com.mathias.pos.dto.ProductResponse;
import com.mathias.pos.entity.Product;

import java.util.List;

public class ProductMapper {

    public static Product toEntity(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setCurrentStock(request.getCurrentStock());
        product.setMinStock(request.getMinStock());
        return product;
    }

    public static ProductResponse toDTO(Product product, List<String> codes) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setCurrentStock(product.getCurrentStock());
        response.setMinStock(product.getMinStock());
        response.setActive(product.isActive());
        response.setCodes(codes);
        return response;
    }

}
