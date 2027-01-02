package com.mathias.pos.mapper;

import com.mathias.pos.dto.CreateProductRequest;
import com.mathias.pos.dto.ProductResponse;
import com.mathias.pos.entity.Product;
import com.mathias.pos.entity.ProductCode;

import java.util.List;

public class ProductMapper {

    public static Product toEntity(CreateProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setCurrentStock(request.getCurrentStock());
        product.setMinStock(request.getMinStock());
        return product;
    }

    public static ProductResponse toDTO(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setCurrentStock(product.getCurrentStock());
        response.setMinStock(product.getMinStock());
        response.setActive(product.isActive());
        response.setCodes(getCodes(product));
        return response;
    }

    private static List<String> getCodes(Product product) {
        return product.getProductCodes()
                .stream()
                .map(ProductCode::getCode)
                .toList();
    }

}
