package com.restaurant.it210session07.bai4.controller;

import com.restaurant.it210session07.bai4.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();
    private static int currentId = 1;

    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }

    // form
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    // save
    @PostMapping("/save")
    public String saveFood(
            @ModelAttribute Food food,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirectAttributes,
            Model model
    ) {

        // validate
        if (file.isEmpty()) {
            model.addAttribute("error", "Chưa chọn ảnh!");
            return "food-add";
        }

        String originalName = file.getOriginalFilename();
        if (originalName == null ||
                !(originalName.endsWith(".jpg") || originalName.endsWith(".png") || originalName.endsWith(".jpeg"))) {
            model.addAttribute("error", "Sai định dạng file!");
            return "food-add";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "food-add";
        }

        try {
            // 🔥 Tạo tên file unique
            String uniqueName = System.currentTimeMillis() + "_" + originalName;

            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String filePath = uploadDir + uniqueName;
            file.transferTo(new File(filePath));

            // set data
            food.setId(currentId++);
            food.setImagePath(filePath);

            foodList.add(food);

            // 🔥 redirect sang detail
            redirectAttributes.addAttribute("id", food.getId());
            redirectAttributes.addFlashAttribute("msg", "Thêm món thành công!");

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Upload lỗi!");
            return "food-add";
        }

        return "redirect:/food/detail";
    }

    // detail
    @GetMapping("/detail")
    public String detail(@RequestParam("id") int id, Model model) {

        for (Food f : foodList) {
            if (f.getId() == id) {
                model.addAttribute("food", f);
                return "food-detail";
            }
        }

        return "redirect:/food/add";
    }
}