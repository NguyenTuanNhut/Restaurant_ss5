package com.restaurant.bai3;

import com.re.restaurant_bai1.model.Dish;
import com.re.restaurant_bai1.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DishEditController {

    @Autowired
    private DishService dishService;

    @GetMapping("/bai3/edit/{id}")
    public String editDish(@PathVariable("id") int id, Model model, RedirectAttributes redirectAttributes) {
        Dish dish = dishService.getDishById(id);
        if (dish == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai2/dishes";
        }
        model.addAttribute("dish", dish);
        return "edit-dish";
    }

    @PostMapping("/bai3/update/{id}")
    public String updateDish(@PathVariable("id") int id, @ModelAttribute Dish dish, RedirectAttributes redirectAttributes) {
        dish.setId(id); // Ensure ID is set
        boolean success = dishService.updateDish(dish);
        if (success) {
            redirectAttributes.addFlashAttribute("message", "Cập nhật món ăn thành công!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Cập nhật thất bại!");
        }
        return "redirect:/bai2/dishes";
    }
}
