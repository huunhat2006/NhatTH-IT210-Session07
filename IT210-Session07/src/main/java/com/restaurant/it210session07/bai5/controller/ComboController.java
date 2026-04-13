package com.restaurant.it210session07.bai5.controller;

import com.restaurant.it210session07.bai5.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.*;

@Controller
@RequestMapping("/combo")
public class ComboController {

    private static final List<Combo> comboList = new ArrayList<>();

    @ModelAttribute("foods")
    public List<String> foods() {
        return List.of("Pizza", "Burger", "Trà sữa", "Gà rán", "Khoai tây");
    }

    @GetMapping("/add")
    public String form(Model model) {
        model.addAttribute("combo", new Combo());
        return "combo-add";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute Combo combo,
            @RequestParam("banner") MultipartFile file,
            Model model
    ) {

        if (combo.getItemList() == null || combo.getItemList().size() < 2) {
            model.addAttribute("error", "Combo phải có ít nhất 2 món!");
            return "combo-add";
        }

        try {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            String path = "C:/RikkeiFood_Temp/" + fileName;

            File dir = new File("C:/RikkeiFood_Temp/");
            if (!dir.exists()) dir.mkdirs();

            file.transferTo(new File(path));
            combo.setBannerPath(path);

            comboList.add(combo);

            System.out.println("COMBO MỚI");
            System.out.println("Tên combo: " + combo.getName());
            System.out.println("Danh sách món: " + combo.getItemList());
            System.out.println("Đường dẫn banner: " + combo.getBannerPath());
            System.out.println("=====================");

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Lỗi upload!");
            return "combo-add";
        }

        return "redirect:/combo/add";
    }
}