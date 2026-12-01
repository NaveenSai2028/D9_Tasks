package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/foods")
public class FoodController {

    private List<Food> foods = new ArrayList<>();

    public FoodController() {
        foods.add(new Food(101, "Margherita Pizza", "Italian", 250.0));
        foods.add(new Food(102, "Chicken Biryani", "Indian", 220.0));
        foods.add(new Food(103, "Veg Burger", "Fast Food", 120.0));
    }

    @GetMapping
    public List<Food> getAllFoods() {
        return foods;
    }

    @GetMapping("/{id}")
    public Food getFoodById(@PathVariable int id) {
        for (Food f : foods) {
            if (f.getId() == id) {
                return f;
            }
        }
        return null;
    }

    @GetMapping("/category")
    public List<Food> getFoodsByCategory(@RequestParam String category) {
        List<Food> result = new ArrayList<>();
        for (Food f : foods) {
            if (f.getCategory().equalsIgnoreCase(category)) {
                result.add(f);
            }
        }
        return result;
    }

    @PostMapping
    public String addFood(@RequestBody Food food) {
        foods.add(food);
        return "Food item added successfully: " + food.getName();
    }

    @PutMapping("/{id}")
    public String updateFood(@PathVariable int id, @RequestBody Food updatedFood) {
        for (Food f : foods) {
            if (f.getId() == id) {
                f.setName(updatedFood.getName());
                f.setCategory(updatedFood.getCategory());
                f.setPrice(updatedFood.getPrice());
                return "Food item with ID " + id + " updated successfully";
            }
        }
        return "Food item with ID " + id + " not found";
    }

    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id) {
        for (int i = 0; i < foods.size(); i++) {
            if (foods.get(i).getId() == id) {
                foods.remove(i);
                return "Food item with ID " + id + " deleted successfully";
            }
        }
        return "Food item with ID " + id + " not found";
    }
}
