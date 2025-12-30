package com.jwt.rating_service.controller;

import com.jwt.rating_service.dto.RatingResponse;
import com.jwt.rating_service.entity.Rating;
import com.jwt.rating_service.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/rate")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getRating(@PathVariable  int id){

        Optional<Rating> rating=ratingService.getRatingByProduct(id);
        if(rating.isEmpty()){
            return new ResponseEntity<>("Nothing found!!",HttpStatus.NOT_FOUND);
        }else {
            return new ResponseEntity<>(rating.get(), HttpStatus.OK);
        }
    }
}
