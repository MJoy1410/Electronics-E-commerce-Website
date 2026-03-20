/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.OrderDetails;
import entity.Orders;
import java.util.List;
import repository.OrderDetailRepository;
import repository.OrderRepository;

/**
 *
 * @author Trần Minh Tuấn
 */
public class OrderService {

    OrderRepository orderRepo = new OrderRepository();
    OrderDetailRepository detailRepo = new OrderDetailRepository();

    public void createOrder(Orders order) {

        orderRepo.create(order);
    }

    public void createOrderDetail(OrderDetails detail) {

        detailRepo.create(detail);
    }

    public void updateOrder(Orders order) {

        orderRepo.updateRec(order);
    }

    public List<Orders> getOrdersByUser(String account) {

        return orderRepo.getOrdersByAccount(account);

    }

    public Orders getOrderById(int id) {

        return orderRepo.getObjectById(id);

    }
    
    public List<Orders> getAllOrders() {

        return orderRepo.getAllOrders();

    }
    
    public List<OrderDetails> getOrderDetails(int orderId){

        return detailRepo.findByOrder(orderId);

    }
}
