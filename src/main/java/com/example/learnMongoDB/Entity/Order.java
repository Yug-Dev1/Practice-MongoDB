package com.example.learnMongoDB.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.lang.annotation.Documented;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    public String id;

    public Integer quantity;
    public String price;
}

