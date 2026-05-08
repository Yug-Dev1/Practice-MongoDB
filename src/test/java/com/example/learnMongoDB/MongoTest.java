package com.example.learnMongoDB;

import com.example.learnMongoDB.Entity.Order;
import com.example.learnMongoDB.Repository.OrderRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;
import java.util.List;

@SpringBootTest
public class MongoTest {

    @Autowired
    private OrderRepo orderrepo;

   @Test
    public void testCreateOrder(){
       for (int i = 10; i < 20; i++) {
           Order order= Order.builder()
                   .price(i*10)
                   .quantity(i)
                   .build();

           order = orderrepo.insert(order);
       }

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
    public void findByPagingNSorting() {
        Pageable pageable = PageRequest.of(0, 5, Sort.by("price").descending());
        Page<Order> page = orderrepo.findAll(pageable);

        page.forEach(System.out::println);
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

    @Test
    public void testDelWrongPrice() {
        List<Order> orders = orderrepo.findIncorrectPrice();
        orderrepo.deleteAll(orders);
    }




}
