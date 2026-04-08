package com.restaurant.bai5.repository;

import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.Map;

@Repository("orderRepo5")
public class OrderRepository {
    private Map<Long, String> orders = new HashMap<>();
    public String findById(Long id) {
        return orders.getOrDefault(id, "Khong tim thay don hang");
    }
    public String save(String info) {
        long newId = orders.size() + 1;
        orders.put(newId, info);
        return "Da tao don hang thanh cong voi ID: " + newId;
    }
    public String delete(Long id) {
        if (orders.containsKey(id)) {
            orders.remove(id);
            return "Da huy don hang so " + id;
        }
        return "Don hang khong ton tai hoac da bi huy truoc do";
    }
}