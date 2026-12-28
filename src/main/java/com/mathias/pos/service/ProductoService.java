package com.mathias.pos.service;

import com.mathias.pos.dto.ProductoRequest;
import com.mathias.pos.dto.ProductoResponse;
import com.mathias.pos.entity.Codigo;
import com.mathias.pos.entity.Producto;
import com.mathias.pos.exception.CodigoDuplicadoException;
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

    public ProductoService(ProductoRepository productoRepository, CodigoRepository codigoRepository) {
        this.productoRepository = productoRepository;
        this.codigoRepository = codigoRepository;
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        validarCodigos(request.getCodigos());

        Producto producto = ProductoMapper.toEntity(request);
        productoRepository.save(producto);

        for (String textoCodigo : request.getCodigos()) {
            Codigo codigo = new Codigo();
            codigo.setCodigo(textoCodigo);
            codigo.setProducto(producto);
            codigoRepository.save(codigo);
        }

        return ProductoMapper.toDTO(producto, request.getCodigos());
    }

    private void validarCodigos(List<String> codigos) {
        Set<String> vistos = new HashSet<>();

        for (String codigo : codigos) {
            if (!vistos.add(codigo)) {
                throw new CodigoDuplicadoException("El código " + codigo + " está repetido en el pedido");
            }

            if (codigoRepository.existsByCodigo(codigo)) {
                throw new CodigoDuplicadoException("El código " + codigo + " ya pertenece a otro producto");
            }
        }
    }

}
