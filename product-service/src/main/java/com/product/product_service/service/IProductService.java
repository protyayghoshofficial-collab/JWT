package com.product.product_service.service;

import com.product.product_service.dto.ProductDto;
import com.product.product_service.entity.Products;

import java.util.List;
import java.util.Optional;

public interface IProductService {
    List<ProductDto> findAll();
    Optional<Products> findById(int productId);
}
