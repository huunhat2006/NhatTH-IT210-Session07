package com.restaurant.it210session07.bai2.controller;

import com.restaurant.it210session07.bai2.model.Category;
import com.restaurant.it210session07.bai2.model.Dish;
import com.restaurant.it210session07.bai2.service.CategoryService;
import com.restaurant.it210session07.bai2.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dish")
public class DishController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private DishService dishService;

    @ModelAttribute("categories")
    public List<Category> loadCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "bai2/dish-add";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Dish dish = dishService.findById(id);
        model.addAttribute("dish", dish);
        return "bai2/dish-edit";
    }

    @GetMapping("/search")
    public String showSearchForm() {
        return "bai2/dish-search";
    }
}