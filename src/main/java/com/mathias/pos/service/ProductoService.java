package com.mathias.pos.service;

import com.mathias.pos.dto.ProductoRequest;
import com.mathias.pos.dto.ProductoResponse;
import com.mathias.pos.entity.Codigo;
import com.mathias.pos.entity.Producto;
import com.mathias.pos.mapper.ProductoMapper;
import com.mathias.pos.repository.CodigoRepository;
import com.mathias.pos.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CodigoRepository codigoRepository;
    private final ProductoMapper productoMapper;

    public ProductoService(ProductoRepository productoRepository, CodigoRepository codigoRepository, ProductoMapper productoMapper) {
        this.productoRepository = productoRepository;
        this.codigoRepository = codigoRepository;
        this.productoMapper = productoMapper;
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        validarCodigos(request.getCodigos());

        Producto producto = productoMapper.toEntity(request);
        productoRepository.save(producto);

        for (String textoCodigo : request.getCodigos()) {
            Codigo codigo = new Codigo();
            codigo.setCodigo(textoCodigo);
            codigo.setProducto(producto);
            codigoRepository.save(codigo);
        }

        return productoMapper.toDTO(producto, request.getCodigos());
    }

    private void validarCodigos(List<String> codigos) {
        Set<String> vistos = new HashSet<>();

        for (String codigo : codigos) {
            if (!vistos.add(codigo)) {
                throw new IllegalArgumentException("El código " + codigo + " está repetido en el pedido");
            }

            if (codigoRepository.existsByCodigo(codigo)) {
                throw new IllegalArgumentException("El código " + codigo + " ya pertenece a otro producto");
            }
        }
    }

}
