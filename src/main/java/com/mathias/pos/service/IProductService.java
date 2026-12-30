package com.mathias.pos.service;

import com.mathias.pos.dto.ProductRequest;
import com.mathias.pos.dto.ProductResponse;

public interface IProductService {

    ProductResponse create(ProductRequest productRequest);

}
