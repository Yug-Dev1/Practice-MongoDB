package com.example.learnMongoDB;

import com.example.learnMongoDB.Entity.Order;
import com.example.learnMongoDB.Repository.OrderRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MongoTest {

    @Autowired
    private OrderRepo orderrepo;

   @Test
    public void testCreateOrder(){
        Order order= Order.builder()
                .price("1550")
                .quantity(50)
                .build();

        order = orderrepo.insert(order);
    }

    @Test
    public void testGetOrder(){
        List<Order> orderList=orderrepo.findByQuantityGreaterThan(40);
        orderList.forEach(System.out::println);
    }

    @Test
    public void testGetAllOrders() {
        List<Order> orders = orderrepo.findAll();
        orders.forEach(System.out::println);
    }

    @Test
    public void testGetSpecificOrders() {
        List<Order> orders = orderrepo.findOrdersWith75PerPrice();
        orders.forEach(System.out::println);
    }

    @Test
    public void testDelSpecificOrders() {
        List<Order> orders = orderrepo.findOrdersWith75PerPrice();
        orderrepo.deleteAll(orders);
    }


}
