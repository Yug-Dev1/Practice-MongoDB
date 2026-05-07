package com.example.learnMongoDB.Entity;

import lombok.Data;
import org.bson.codecs.pojo.annotations.BsonId;
import org.springframework.data.annotation.Id;

import java.lang.annotation.Documented;

@Data
public class Order {
    @Id
    public String id;

    public Integer quantity;
    public String price;
}

