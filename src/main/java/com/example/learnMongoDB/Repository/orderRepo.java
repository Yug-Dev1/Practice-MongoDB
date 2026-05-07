package com.example.learnMongoDB.Repository;

import com.example.learnMongoDB.Entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface orderRepo extends MongoRepository<Order, String> {


}
