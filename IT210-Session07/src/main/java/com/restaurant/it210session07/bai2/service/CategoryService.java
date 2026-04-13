package com.restaurant.it210session07.bai2.service;

import com.restaurant.it210session07.bai2.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    public List<Category> getAllCategories() {
        return List.of(
                new Category(1, "Món chính"),
                new Category(2, "Đồ uống"),
                new Category(3, "Tráng miệng"),
                new Category(4, "Topping")
        );
    }
}