package com.product.product_service.controller;

import com.jwt.rating_service.entity.Rating;
import com.product.product_service.dto.ProductDto;
import com.product.product_service.dto.RatingResponse;
import com.product.product_service.entity.Products;
import com.product.product_service.service.IProductService;
import com.product.product_service.service.WebClientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {

    private static final Logger log= LoggerFactory.getLogger(ProductController.class);
    @Autowired
    private IProductService productService;
    @Autowired
    private WebClientService webClientService;

    @GetMapping("/all")
    public ResponseEntity<List<ProductDto>> getProducts(Authentication authentication){
        System.out.println(authentication.getName());
        List<ProductDto> dtos =productService.findAll();

        return new ResponseEntity<>(dtos,HttpStatus.FOUND);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getProductbyId(@PathVariable int id, @RequestHeader("Authorization") String token){
        Optional<Products>p=productService.findById(id);
        if(p.isPresent()){
            ProductDto productDto=new ProductDto();
            productDto.setName(p.get().getName());
            productDto.setPrice(p.get().getPrice());
            productDto.setQty(p.get().getQty());
            productDto.setActive(p.get().isActive());

            Rating rating=webClientService.getRatting(id,token);

            RatingResponse res=new RatingResponse();
            res.setRating(rating.getRating());
            res.setRateBy(rating.getRateBy());
            res.setName(productDto.getName());
            res.setQty(productDto.getQty());
            res.setActive(productDto.isActive());
            res.setPrice(productDto.getPrice());

            log.info(res.toString());



            return new ResponseEntity<>(res,HttpStatus.FOUND);
        }else{
            return new ResponseEntity<>("Product not found",HttpStatus.NOT_FOUND);
        }
    }
}
