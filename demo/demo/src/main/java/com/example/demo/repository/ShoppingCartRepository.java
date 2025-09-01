package com.example.demo.repository;

import com.example.demo.model.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Long> {
    // Không cần thêm phương thức tìm kiếm vì sẽ sử dụng phương thức save() của JpaRepository
    // Phương thức kiểm tra userid có trong bảng không
    boolean existsByUserid(String userid);
    List<ShoppingCart> findByUserid(String userid);
    @Query("SELECT SUM(sc.price * sc.quantity) FROM ShoppingCart sc WHERE sc.userid = :userid")
    Double calculateTotalPriceByUserId(@Param("userid") String userid);// Tìm các sản phẩm theo 'userid'
    // Xóa tất cả các bản ghi có userid tương ứng
    void deleteByUserid(String userid);
}