package com.example.learnMongoDB.Entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Specs {
    public Integer chip;
    public String RAM;
    public String Cooling;
}