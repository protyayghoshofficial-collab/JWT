package com.product.product_service.service;

import com.jwt.rating_service.entity.Rating;
import com.product.product_service.config.WebClientConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

@Service
public class WebClientService {
    @Autowired
    private WebClientConfig webClientConfig;

    public Rating getRatting(int id, String token){
        return webClientConfig.webClient().get()
                .uri("http://localhost:9393/rate/{id}",id)
                .header(HttpHeaders.AUTHORIZATION,token)
                .retrieve()
                .bodyToMono(Rating.class)
                .block();
    }
}
