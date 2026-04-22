package com.re.restaurant_bai1.service;


import com.re.restaurant_bai1.model.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {

    public List<Dish> getAllDishes() {
        List<Dish> list = new ArrayList<>();

        list.add(new Dish(1, "Phở bò", 50000, true));
        list.add(new Dish(2, "Bún chả", 45000, false));
        list.add(new Dish(3, "Cơm tấm", 40000, true));

        return list;
    }

    public Dish getDishById(int id) {
        return getAllDishes().stream()
                .filter(dish -> dish.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean updateDish(Dish updatedDish) {
        List<Dish> dishes = getAllDishes();
        for (Dish dish : dishes) {
            if (dish.getId() == updatedDish.getId()) {
                dish.setName(updatedDish.getName());
                dish.setPrice(updatedDish.getPrice());
                dish.setAvailable(updatedDish.isAvailable());
                return true;
            }
        }
        return false;
    }
}
