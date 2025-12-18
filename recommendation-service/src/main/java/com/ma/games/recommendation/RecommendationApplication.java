package com.ma.games.recommendation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;

@SpringBootApplication
@EnableKafka
public class RecommendationApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(RecommendationApplication.class, args);
    }
    
    @KafkaListener(topics = "user-rated-game", 
                   groupId = "recommendation-service-group",
                   properties = {
                       "value.deserializer=org.apache.kafka.common.serialization.StringDeserializer"
                   })
    public void listen(String message) {
        System.out.println("====== SUCCESS! KAFKA MESSAGE RECEIVED ======");
        System.out.println("Received: " + message);
        System.out.println("==============================================");
    }
}