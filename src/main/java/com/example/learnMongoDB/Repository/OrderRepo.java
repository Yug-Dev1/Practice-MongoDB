package com.example.learnMongoDB.Repository;

import com.example.learnMongoDB.Entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface OrderRepo extends MongoRepository<Order, String> {

    List<Order> findByQuantityGreaterThan(Integer quantity);

    @Query("{$expr:{$gt:[{$divide:[{$toDouble:'$price'},'$quantity']},74]}}")
    List<Order> findOrdersWith75PerPrice();

    @Query("{price:'10*i'}")
    List<Order> findIncorrectPrice();

    List<Order> findBySpecsChip(Integer chip);
}
