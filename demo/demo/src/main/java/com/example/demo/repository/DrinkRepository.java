package com.example.demo.repository;

import com.example.demo.model.Drink;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DrinkRepository extends JpaRepository<Drink, Integer> {

    // Kiểm tra xem drinkname đã tồn tại chưa
    boolean existsByDrinkname(String drinkname);

    // Tìm đồ uống theo drinkname
    Drink findByDrinkname(String drinkname);
}
