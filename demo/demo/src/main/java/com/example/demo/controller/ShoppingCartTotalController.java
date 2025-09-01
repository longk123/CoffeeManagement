package com.example.demo.controller;

import com.example.demo.model.UserRequest;
import com.example.demo.service.ShoppingCartTotalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/photoshopping")
public class ShoppingCartTotalController {

    @Autowired
    private ShoppingCartTotalService shoppingCartTotalService;

    @PostMapping("/addOrUpdate")
    public ResponseEntity<String> addOrUpdateTotalPrice(@RequestBody UserRequest userRequest) {
        // Gọi service để tính toán và lưu thông tin vào bảng photoshopping
        shoppingCartTotalService.addOrUpdateTotalPrice(userRequest.getUserid(), userRequest.getDiscount());
        return ResponseEntity.ok("Sum and discount updated successfully for userid: " + userRequest.getUserid());
    }

    @PostMapping("/applyDiscount")
    public ResponseEntity<String> applyDiscountAndCalculateTotal(@RequestBody UserRequest userRequest) {
        try {
            // Gọi service để tính toán total sau khi áp dụng discount
            shoppingCartTotalService.applyDiscountAndCalculateTotal(userRequest.getUserid());
            return ResponseEntity.ok("Total price updated successfully for userid: " + userRequest.getUserid());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    // API để xóa hàng dựa vào userid
    @DeleteMapping("/delete")
    public String deleteCartItem(@RequestParam String userid) {
        boolean result = shoppingCartTotalService.deleteCartItemByUserid(userid);
        if (result) {
            return "Hàng đã được xóa thành công.";
        } else {
            return "Không tìm thấy hàng với userid: " + userid;
        }
    }
}
