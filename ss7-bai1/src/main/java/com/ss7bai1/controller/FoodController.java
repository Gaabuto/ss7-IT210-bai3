package com.ss7bai1.controller;

import com.ss7bai1.model.dto.Food;
import com.ss7bai1.model.dto.FoodDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/foods")
public class FoodController {

    private static List<Food> foodList = new ArrayList<>();

    @GetMapping("/add")
    public String initAddFood(Model model) {
        model.addAttribute("foodDTO", new FoodDTO());
        return "addFood";
    }

    @PostMapping("/add")
    public String addFood(@ModelAttribute("foodDTO") FoodDTO foodDTO) {

        MultipartFile file = foodDTO.getImagePath();

        if (file.isEmpty()) {
            System.out.println("Lỗi: Chưa chọn file!");
            return "addFood";
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") ||
                        fileName.endsWith(".png") ||
                        fileName.endsWith(".jpeg"))) {

            System.out.println("Lỗi: File phải là ảnh!");
            return "addFood";
        }

        if (foodDTO.getPrice() < 0) {
            System.out.println("Lỗi: Giá phải >= 0");
            return "addFood";
        }

        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dest = new File(uploadDir + fileName);
            file.transferTo(dest);

            // ✔ Tạo Food
            Food food = new Food(
                    foodDTO.getName(),
                    foodDTO.getPrice()
            );
            food.setImagePath(dest.getAbsolutePath());

            // ✔ Lưu list
            foodList.add(food);

            // ✔ Log
            System.out.println("Đã thêm món:");
            System.out.println("Tên: " + food.getName());
            System.out.println("Giá: " + food.getPrice());
            System.out.println("Ảnh: " + food.getImagePath());
            System.out.println("Tổng số món: " + foodList.size());

        } catch (Exception e) {
            e.printStackTrace();
            return "addFood";
        }

        return "addFood";
    }
}