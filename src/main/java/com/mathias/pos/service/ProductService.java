package com.mathias.pos.service;

import com.mathias.pos.dto.CreateProductRequest;
import com.mathias.pos.dto.ProductResponse;
import com.mathias.pos.dto.UpdateProductRequest;
import com.mathias.pos.entity.Product;
import com.mathias.pos.entity.ProductCode;
import com.mathias.pos.exception.DuplicateCodeException;
import com.mathias.pos.exception.NotFoundException;
import com.mathias.pos.mapper.ProductMapper;
import com.mathias.pos.repository.ProductCodeRepository;
import com.mathias.pos.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ProductService implements IProductService {

    private final ProductRepository productRepository;
    private final ProductCodeRepository productCodeRepository;

    public ProductService(ProductRepository productRepository, ProductCodeRepository productCodeRepository) {
        this.productRepository = productRepository;
        this.productCodeRepository = productCodeRepository;
    }

    @Override
    @Transactional
    public ProductResponse create(CreateProductRequest request) {
        validateCodes(request.getCodes());

        Product product = ProductMapper.toEntity(request);
        productRepository.save(product);

        addCodes(product, request.getCodes());

        return ProductMapper.toDTO(product);
    }

    @Override
    public List<ProductResponse> findAll() {
        return productRepository.findAllByActiveTrue()
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }

    @Override
    public ProductResponse findByCode(String code) {
        ProductCode productCode = productCodeRepository.findByCodeAndProductActiveTrue(code)
                .orElseThrow(() -> new NotFoundException("Product with code " + code + " not found"));

        return ProductMapper.toDTO(productCode.getProduct());
    }

    @Override
    @Transactional
    public ProductResponse update(Long id, UpdateProductRequest request) {
        Product product = productRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));

        productCodeRepository.deleteAll(product.getProductCodes());
        productCodeRepository.flush();
        product.getProductCodes().clear();

        validateCodes(request.getCodes());
        addCodes(product, request.getCodes());

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setMinStock(request.getMinStock());

        return ProductMapper.toDTO(product);
    }

    @Override
    public void activateById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));

        product.setActive(true);
        productRepository.save(product);
    }

    @Override
    public void deactivateById(Long id) {
        Product product = productRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));

        product.setActive(false);
        productRepository.save(product);
    }

    private void addCodes(Product product, List<String> codes) {
        for (String code : codes) {
            ProductCode productCode = new ProductCode();
            productCode.setCode(code);
            productCode.setProduct(product);
            productCodeRepository.save(productCode);
            product.getProductCodes().add(productCode);
        }
    }

    private void validateCodes(List<String> codes) {
        Set<String> seen = new HashSet<>();

        for (String code : codes) {
            if (!seen.add(code)) {
                throw new DuplicateCodeException("Code " + code + " is repeated in the request");
            }

            if (productCodeRepository.existsByCode(code)) {
                throw new DuplicateCodeException("Code " + code + " already belongs to another product");
            }
        }
    }

}
