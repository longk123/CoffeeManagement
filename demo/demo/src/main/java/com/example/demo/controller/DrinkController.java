package com.example.demo.controller;

import com.example.demo.model.Drink;
import com.example.demo.service.DrinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/drinks")
public class DrinkController {

    @Autowired
    private DrinkService drinkService;

    @PostMapping("/add")
    public ResponseEntity<String> addDrink(@RequestBody Drink drink) {
        // Gọi service để thêm đồ uống
        String result = drinkService.addDrink(drink);

        // Kiểm tra kết quả từ service và trả về phản hồi tương ứng
        if (result.equals("Drink added successfully!")) {
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
    }

    @DeleteMapping("/delete/{drinkname}")
    public ResponseEntity<String> deleteDrink(@PathVariable String drinkname) {
        String result = drinkService.deleteDrink(drinkname);
        if (result.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/update/{drinkname}")
    public ResponseEntity<String> updateDrink(@PathVariable String drinkname, @RequestBody Drink newDrinkData) {
        // Gọi service để cập nhật đồ uống
        String result = drinkService.updateDrink(drinkname, newDrinkData);

        // Kiểm tra kết quả từ service và trả về phản hồi tương ứng
        if (result.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}
