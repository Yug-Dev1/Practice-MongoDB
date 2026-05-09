package com.example.learnMongoDB;

import com.example.learnMongoDB.Entity.Order;
import com.example.learnMongoDB.Entity.Specs;
import com.example.learnMongoDB.Repository.OrderRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class LearnRelationshipsMongo {

    @Autowired
    private OrderRepo orderrepo;

    @Test
    public void testCreateOrder(){
        Order order= Order.builder()
                    .price(1000)
                    .quantity(10)
                    .specs(Specs.builder()
                            .chip(10)
                            .RAM("RTX 8GB")
                            .Cooling("Water Cooling")
                            .build())
                    .build();

            order = orderrepo.insert(order);

    }

    @Test
    public void findByChip(){
        var order=orderrepo.findBySpecsChip(10);

        order.forEach(System.out::println);
    }

}
