package com.restaurant.it210session15bai1.repository;

import com.restaurant.it210session15bai1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer stockQuantity
    );
}
//Phần 1 – Phân tích logic:
//Sai toán tử so sánh giá
//Method dùng LessThan ( < maxPrice ) trong khi nghiệp vụ yêu cầu ≤ maxPrice.
//Hệ quả: sản phẩm có giá đúng bằng mức lọc bị loại.
//Thiếu điều kiện tồn kho
//Method không có điều kiện stockQuantity > 0.
//Hệ quả: sản phẩm hết hàng vẫn hiển thị.
