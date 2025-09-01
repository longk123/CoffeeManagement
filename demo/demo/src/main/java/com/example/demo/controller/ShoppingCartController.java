package com.example.demo.controller;

import com.example.demo.model.ShoppingCartRequest;
import com.example.demo.service.ShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shoppingcart")
public class ShoppingCartController {

    @Autowired
    private ShoppingCartService shoppingCartService;

    // API để thêm một hàng vào bảng shoppingcarts
    @PostMapping("/create")
    public ResponseEntity<String> createShoppingCart(@RequestBody ShoppingCartRequest request) {
        try {
            // Gọi service để tạo giỏ hàng
            String result = shoppingCartService.createShoppingCart(
                    request.getUserid(),
                    request.getDrinkname(),
                    request.getPrice(),
                    request.getImg()
            );

            if (result.equals("Shopping cart added successfully!")) {
                return ResponseEntity.status(201).body(result); // Trả về 201 nếu thành công
            } else {
                return ResponseEntity.status(400).body("Failed to add shopping cart."); // Trả về 400 nếu thất bại
            }
        } catch (Exception e) {
            // Log chi tiết lỗi
            e.printStackTrace();
            return ResponseEntity.status(400).body("Bad Request: " + e.getMessage());
        }
    }

    // API kiểm tra xem userid có tồn tại trong bảng shoppingcarts không
    @GetMapping("/checkUserId")
    public ResponseEntity<Boolean> checkUserId(@RequestParam("userid") String userid) {
        boolean exists = shoppingCartService.isUserIdExists(userid);
        return ResponseEntity.ok(exists);  // Trả về true hoặc false
    }

    // API để tăng quantity dựa vào userid và drinkname
    @PostMapping("/increase")
    public ResponseEntity<String> increaseQuantity(
            @RequestParam String userid,
            @RequestParam String drinkname
    ) {
        try {
            String result = shoppingCartService.increaseQuantity(userid, drinkname);

            if (result.equals("Quantity increased successfully!")) {
                return ResponseEntity.status(200).body(result); // Trả về 200 nếu thành công
            } else {
                return ResponseEntity.status(400).body(result); // Trả về 400 nếu không tìm thấy bản ghi
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Internal Server Error: " + e.getMessage());
        }
    }

    // API để giảm quantity dựa vào userid và drinkname
    @PostMapping("/decrease")
    public ResponseEntity<String> decreaseQuantity(
            @RequestParam String userid,
            @RequestParam String drinkname
    ) {
        try {
            String result = shoppingCartService.decreaseQuantity(userid, drinkname);

            if (result.equals("Quantity decreased successfully!")) {
                return ResponseEntity.status(200).body(result); // Trả về 200 nếu thành công
            } else {
                return ResponseEntity.status(400).body(result); // Trả về 400 nếu không tìm thấy bản ghi
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Internal Server Error: " + e.getMessage());
        }
    }

    // API để xóa một hàng trong bảng shoppingcart dựa vào userid và drinkname
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteItem(
            @RequestParam String userid,
            @RequestParam String drinkname
    ) {
        try {
            String result = shoppingCartService.deleteItem(userid, drinkname);

            if (result.equals("Item deleted successfully!")) {
                return ResponseEntity.status(200).body(result); // Trả về 200 nếu thành công
            } else {
                return ResponseEntity.status(400).body(result); // Trả về 400 nếu không tìm thấy bản ghi
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Internal Server Error: " + e.getMessage());
        }
    }

    @GetMapping("/total")
    public ResponseEntity<Double> getTotalPrice(@RequestParam String userid) {
        Double totalPrice = shoppingCartService.getTotalPriceByUserId(userid);
        return ResponseEntity.ok(totalPrice);
    }

    // API xóa tất cả hàng có cùng userid
    @DeleteMapping("/delete-by-userid/{userid}")
    public void deleteItemsByUserId(@PathVariable String userid) {
        shoppingCartService.deleteItemsByUserId(userid);
    }
}
