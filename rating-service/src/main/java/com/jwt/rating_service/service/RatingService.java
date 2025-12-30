package com.jwt.rating_service.service;

import com.jwt.rating_service.entity.Rating;

import java.util.Optional;

public interface RatingService {
    Optional<Rating> getRatingByProduct(int id);
    int giveRating(int id, int rating);
}
