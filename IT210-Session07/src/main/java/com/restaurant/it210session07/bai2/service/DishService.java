package com.restaurant.it210session07.bai2.service;

import com.restaurant.it210session07.bai2.model.Dish;
import org.springframework.stereotype.Service;

@Service
public class DishService {

    public Dish findById(int id) {
        Dish dish = new Dish();
        dish.setId(id);
        dish.setName("Phở bò");
        dish.setPrice(50000);
        dish.setCategoryId(1);
        return dish;
    }
}