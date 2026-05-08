package com.example.learnMongoDB;

import com.mongodb.internal.VisibleForTesting;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.core.mapping.TextScore;

@SpringBootApplication
public class LearnMongoDbApplication {

	public static void main(String[] args) {
		SpringApplication.run(LearnMongoDbApplication.class, args);
	}

}
