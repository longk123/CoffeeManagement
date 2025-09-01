package com.example.demo.service;

import com.example.demo.model.ShoppingCart;
import com.example.demo.repository.ShoppingCartRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class ShoppingCartService {

    @Autowired
    private ShoppingCartRepository shoppingCartRepository;

    // Phương thức tạo giỏ hàng mới
    public String createShoppingCart(String userid, String drinkname, float price, String img) {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setUserid(userid);
        shoppingCart.setDrinkname(drinkname);
        shoppingCart.setPrice(price);
        shoppingCart.setImg(img);

        shoppingCartRepository.save(shoppingCart);
        return "Shopping cart added successfully!";
    }

    // Phương thức kiểm tra userid trong bảng shoppingcarts
    public boolean isUserIdExists(String userid) {
        return shoppingCartRepository.existsByUserid(userid);
    }


    @Autowired
    private JdbcTemplate jdbcTemplate;  // Inject JdbcTemplate

    // Tăng Quantity dựa vào userid và drinkname
    public String increaseQuantity(String userid, String drinkname) {
        try {
            // Truy vấn SQL để tăng quantity lên 1
            String query = "UPDATE shoppingcart SET quantity = quantity + 1 WHERE userid = ? AND drinkname = ?";

            int rowsAffected = jdbcTemplate.update(query, userid, drinkname);

            if (rowsAffected > 0) {
                return "Quantity increased successfully!";
            } else {
                return "No record found with the provided userid and drinkname.";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error while increasing quantity.";
        }
    }

    // Giảm Quantity dựa vào userid và drinkname nhưng không nhỏ hơn 1
    public String decreaseQuantity(String userid, String drinkname) {
        try {
            // Truy vấn SQL để giảm quantity xuống 1 nhưng không nhỏ hơn 1
            String query = "UPDATE shoppingcart SET quantity = CASE WHEN quantity > 1 THEN quantity - 1 ELSE quantity END WHERE userid = ? AND drinkname = ?";

            int rowsAffected = jdbcTemplate.update(query, userid, drinkname);

            if (rowsAffected > 0) {
                return "Quantity decreased successfully!";
            } else {
                return "No record found with the provided userid and drinkname.";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error while decreasing quantity.";
        }
    }

    // Phương thức xóa hàng trong bảng shoppingcart theo userid và drinkname
    public String deleteItem(String userid, String drinkname) {
        try {
            // Truy vấn SQL để xóa bản ghi có userid và drinkname tương ứng
            String query = "DELETE FROM shoppingcart WHERE userid = ? AND drinkname = ?";

            int rowsAffected = jdbcTemplate.update(query, userid, drinkname);

            if (rowsAffected > 0) {
                return "Item deleted successfully!";
            } else {
                return "No record found with the provided userid and drinkname.";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error while deleting item.";
        }
    }

    public Double getTotalPriceByUserId(String userid) {
        return shoppingCartRepository.calculateTotalPriceByUserId(userid);
    }
    // Xóa tất cả các bản ghi với cùng userid (được bao quanh bởi giao dịch)
    @Transactional
    public void deleteItemsByUserId(String userid) {
        // Xóa tất cả các hàng có cùng userid
        shoppingCartRepository.deleteByUserid(userid);
    }
}
