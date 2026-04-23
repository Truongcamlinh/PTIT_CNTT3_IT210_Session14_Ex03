package com.session14.ex03.service;

import com.session14.ex03.entity.Order;
import com.session14.ex03.entity.Wallet;
import com.session14.ex03.repository.OrderRepository;
import com.session14.ex03.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {
    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private WalletRepository walletRepo;

    @Transactional
    public void processPayment(Long orderId, Long walletId) {

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order không tồn tại"));

        Wallet wallet = walletRepo.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet không tồn tại"));

        double amount = order.getTotalAmount();

        if (wallet.getBalance() < amount) {
            throw new RuntimeException("Không đủ tiền");
        }

        order.setStatus("PAID");
        wallet.setBalance(wallet.getBalance() - amount);
    }
}