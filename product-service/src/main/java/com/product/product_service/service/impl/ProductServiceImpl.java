package com.product.product_service.service.impl;

import com.product.product_service.dto.ProductDto;
import com.product.product_service.entity.Products;
import com.product.product_service.repo.ProductRepo;
import com.product.product_service.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    private ProductRepo repo;

    @Override
    public List<ProductDto> findAll() {
        List<Products>p =repo.findAll();
        List<ProductDto> dto=new ArrayList<>();

        for(Products products: p){
            ProductDto pd=new ProductDto();
            pd.setName(products.getName());
            pd.setPrice(products.getPrice());
            pd.setQty(products.getQty());
            pd.setActive(products.isActive());
            dto.add(pd);
        }

        return dto;
    }

    @Override

    public Optional<Products> findById(int productId) {
        return repo.findById(productId);
    }

}
