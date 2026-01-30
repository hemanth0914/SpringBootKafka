package net.javaguides.springboot.kafka;

import net.javaguides.springboot.payload.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);

//    @KafkaListener(topicPartitions = {@TopicPartition(topic = "javatechies", partitions = {"2"})}, id = "myGroup")
//    public void consume(String message){
//        LOGGER.info(String.format("Message received -> %s", message));
//    }


//    @KafkaListener(topics = "javatechie", groupId = "myGroup")
//    public void jsonConsume(User message){
//        LOGGER.info(String.format("Json Message received -> %s", message.toString()));
//    }
}
