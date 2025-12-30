package com.jwt.rating_service.service.impl;

import com.jwt.rating_service.entity.Rating;
import com.jwt.rating_service.repo.RatingRepo;
import com.jwt.rating_service.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RatingServiceImpl implements RatingService {
    @Autowired
    private RatingRepo repo;

    @Override
    public Optional<Rating> getRatingByProduct(int id) {
        return repo.findById(id);
    }

    @Override
    public int giveRating(int id, int ratingIn) {
        Optional<Rating>rating=repo.findById(id);
        if(rating.isPresent()){
            int rate=rating.get().getRating();
            int rateBy=rating.get().getRateBy();
            int avgRate=(rate+ratingIn)/(rateBy+1);
            rating.get().setRating(avgRate);
            rating.get().setRateBy(rateBy+1);
        }

        repo.save(rating.get());

        return rating.get().getRating();
    }
}
