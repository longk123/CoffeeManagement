package com.example.demo.repository;

import com.example.demo.model.ShoppingCartTotal;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShoppingCartTotalRepository extends JpaRepository<ShoppingCartTotal, String> {

    Optional<ShoppingCartTotal> findByUserid(String userid);

    @Modifying
    @Transactional
    @Query("UPDATE ShoppingCartTotal st SET st.sum = :sum, st.discount = :discount WHERE st.userid = :userid")
    void updateSumAndDiscount(@Param("userid") String userid, @Param("sum") Double sum, @Param("discount") float discount);

    @Modifying
    @Transactional
    @Query("INSERT INTO ShoppingCartTotal (userid, sum, discount) VALUES (:userid, :sum, :discount)")
    void insertSumAndDiscount(@Param("userid") String userid, @Param("sum") Double sum, @Param("discount") float discount);

    @Modifying
    @Transactional
    @Query("UPDATE ShoppingCartTotal st SET st.total = :total WHERE st.userid = :userid")
    void updateTotal(@Param("userid") String userid, @Param("total") Double total);
}
