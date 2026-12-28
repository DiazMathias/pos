package com.mathias.pos.mapper;

import com.mathias.pos.dto.ProductoRequest;
import com.mathias.pos.dto.ProductoResponse;
import com.mathias.pos.entity.Producto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductoMapper {

    public Producto toEntity(ProductoRequest request) {
        Producto producto = new Producto();
        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setStockActual(request.getStockActual());
        producto.setStockMinimo(request.getStockMinimo());
        return producto;
    }

    public ProductoResponse toDTO(Producto producto, List<String> codigos) {
        ProductoResponse response = new ProductoResponse();
        response.setId(producto.getId());
        response.setNombre(producto.getNombre());
        response.setPrecio(producto.getPrecio());
        response.setStockActual(producto.getStockActual());
        response.setStockMinimo(producto.getStockMinimo());
        response.setActivo(producto.isActivo());
        response.setCodigos(codigos);
        return response;
    }

}
