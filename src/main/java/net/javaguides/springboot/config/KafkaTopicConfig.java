package net.javaguides.springboot.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
    @Bean
    public NewTopic javaguidesTopic(){
        return TopicBuilder.name("javatechie")
                .build();
    }
//
//    @Bean
//    public NewTopic jsonjavaguidesTopic(){
//        return TopicBuilder.name("jsonjavaguides")
//                .build();
//    }
}
