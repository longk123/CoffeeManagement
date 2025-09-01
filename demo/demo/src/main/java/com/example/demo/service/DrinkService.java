package com.example.demo.service;

import com.example.demo.model.Drink;
import com.example.demo.repository.DrinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DrinkService {

    @Autowired
    private DrinkRepository drinkRepository;

    public String addDrink(Drink drink) {
        try {
            // Kiểm tra xem drinkname đã tồn tại chưa
            if (drinkRepository.existsByDrinkname(drink.getDrinkname())) {
                return "Error: Drink with this name already exists!";
            }
            drinkRepository.save(drink);
            return "Drink added successfully!";
        } catch (Exception e) {
            return "Error adding drink: " + e.getMessage();
        }
    }

    public String deleteDrink(String drinkname) {
        try {
            if (drinkRepository.existsByDrinkname(drinkname)) {
                // Tìm và xóa đồ uống theo drinkname
                Drink drink = drinkRepository.findByDrinkname(drinkname);
                drinkRepository.delete(drink);
                return "Drink deleted successfully!";
            } else {
                return "Error: Drink not found!";
            }
        } catch (Exception e) {
            return "Error deleting drink: " + e.getMessage();
        }
    }

    public String updateDrink(String drinkname, Drink newDrinkData) {
        try {
            if (drinkRepository.existsByDrinkname(drinkname)) {
                // Tìm đồ uống theo drinkname và cập nhật
                Drink existingDrink = drinkRepository.findByDrinkname(drinkname);
                existingDrink.setDrinkname(newDrinkData.getDrinkname());
                existingDrink.setPrice(newDrinkData.getPrice());
                existingDrink.setImg(newDrinkData.getImg());
                drinkRepository.save(existingDrink);
                return "Drink updated successfully!";
            } else {
                return "Error: Drink not found!";
            }
        } catch (Exception e) {
            return "Error updating drink: " + e.getMessage();
        }
    }
}
