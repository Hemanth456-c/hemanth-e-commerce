package com.ecommerce.service;

import com.ecommerce.dao.OrderDao;
import com.ecommerce.model.OrderRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderDao orderDao;

    public OrderService(OrderDao orderDao) {
        this.orderDao = orderDao;
    }

    @Transactional
    public long placeOrder(OrderRequest request) {
        return orderDao.saveOrder(request);
    }
}
