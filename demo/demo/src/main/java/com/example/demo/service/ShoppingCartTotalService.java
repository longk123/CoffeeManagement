package com.example.demo.service;

import com.example.demo.model.ShoppingCartTotal;
import com.example.demo.repository.ShoppingCartRepository;
import com.example.demo.repository.ShoppingCartTotalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ShoppingCartTotalService {

    @Autowired
    private ShoppingCartTotalRepository shoppingCartTotalRepository;

    @Autowired
    private ShoppingCartRepository shoppingCartRepository;

    /**
     * Tính toán tổng tiền và cập nhật hoặc thêm mới vào bảng shoppingcarttotal.
     *
     * @param userid  ID người dùng
     * @param discount Mức chiết khấu áp dụng (float)
     */
    public void addOrUpdateTotalPrice(String userid, float discount) {
        // Tính tổng tiền từ bảng shoppingcart
        Double sum = shoppingCartRepository.calculateTotalPriceByUserId(userid);

        // Kiểm tra xem userid đã có trong bảng shoppingcarttotal chưa
        Optional<ShoppingCartTotal> existingTotal = shoppingCartTotalRepository.findByUserid(userid);

        if (existingTotal.isPresent()) {
            // Nếu userid đã có, cập nhật sum và discount
            shoppingCartTotalRepository.updateSumAndDiscount(userid, sum, discount);
        } else {
            // Nếu chưa có, thêm mới sum và discount vào bảng shoppingcarttotal
            shoppingCartTotalRepository.insertSumAndDiscount(userid, sum, discount);
        }
    }

    /**
     * Tính toán và áp dụng discount vào tổng tiền trong bảng shoppingcarttotal.
     *
     * @param userid ID người dùng
     */
    public void applyDiscountAndCalculateTotal(String userid) {
        Optional<ShoppingCartTotal> shoppingCartTotalOpt = shoppingCartTotalRepository.findByUserid(userid);

        if (shoppingCartTotalOpt.isPresent()) {
            ShoppingCartTotal shoppingCartTotal = shoppingCartTotalOpt.get();
            Double sum = shoppingCartTotal.getSum();
            Double discount = shoppingCartTotal.getDiscount();  // Discount là float

            // Tính total sau khi áp dụng discount
            Double total = sum - (sum * (discount / 100));

            // Cập nhật trường total trong bảng
            shoppingCartTotalRepository.updateTotal(userid, total);
        } else {
            throw new RuntimeException("Không tìm thấy thông tin cho userid: " + userid);
        }
    }
    // Hàm xóa hàng dựa vào userid
    public boolean deleteCartItemByUserid(String userid) {
        if (shoppingCartTotalRepository.existsById(userid)) {
            shoppingCartTotalRepository.deleteById(userid);
            return true;
        }
        return false; // Trả về false nếu không tìm thấy user
    }
}
