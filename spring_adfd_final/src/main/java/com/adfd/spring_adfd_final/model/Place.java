package com.adfd.spring_adfd_final.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Place {
    private Long id;
    private String name;
    private String imageUrl;
    private double rating;
    private boolean isFavorite;
}
