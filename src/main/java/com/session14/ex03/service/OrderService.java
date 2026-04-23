package com.session14.ex03.service;

import com.session14.ex03.entity.Order;
import com.session14.ex03.entity.Product;
import com.session14.ex03.repository.OrderRepository;
import com.session14.ex03.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private ProductRepository productRepo;

    @Transactional
    public void cancelOrder(Long orderId) {
        if (orderId == null) {
            throw new RuntimeException("Order ID không được để trống");
        }

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại"));
        order.setStatus("CANCELLED");

        Long productId = order.getProductId();
        if (productId == null) {
            throw new RuntimeException("Đơn hàng không có productId");
        }

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        product.setStock(product.getStock() + order.getQuantity());
        orderRepo.save(order);
        productRepo.save(product);
    }
}