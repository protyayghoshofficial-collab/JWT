package com.product.product_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RatingResponse {
    private String name;
    private String price;
    private  int qty;
    private boolean active;
    private int rating;
    private int rateBy;
}
