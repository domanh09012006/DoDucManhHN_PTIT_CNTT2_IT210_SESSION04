package com.restaurant.bai2.repository;

import org.springframework.stereotype.Repository;

@Repository("orderRepositoryBai2")
public class OrderRepository {
    public String getAllOrders() {
        return "Danh sách đơn hàng bài 2";
    }

    public String getOrderById(Long id) {
        return "Thông tin đơn hàng bài 2 với ID: " + id;
    }
}