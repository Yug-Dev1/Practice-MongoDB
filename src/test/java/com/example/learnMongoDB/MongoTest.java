package com.example.learnMongoDB;

import com.example.learnMongoDB.Entity.Order;
import com.example.learnMongoDB.Repository.OrderRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MongoTest {

    @Autowired
    private OrderRepo orderrepo;

   @Test
    public void testCreateOrder(){
        Order order= Order.builder()
                .price("1500")
                .quantity(20)
                .build();

        order = orderrepo.insert(order);
    }
}
