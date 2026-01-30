package net.javaguides.springboot.kafka;

import net.javaguides.springboot.payload.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.util.List;
import java.util.stream.Stream;

@Service
public class JsonKafkaConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(JsonKafkaConsumer.class);
    @RetryableTopic(attempts = "4")
    @KafkaListener(topics = "javatechie", groupId = "myGroup")
    public void consume(User message) {
        LOGGER.info(String.format("Message received -> %s", message.toString()));
        List<String> restrictedIPAddress = Stream.of("192.168.3.0", "192.168.4.0",
                "192.168.5.0", "192.168.6.0").toList();
        String userIPAddress = message.getIpAddress();
        if (restrictedIPAddress.contains(userIPAddress)) {
            throw new RuntimeException(String.format("Invalid IPAddress received! -> ", userIPAddress));
        }
    }

    @DltHandler
    public void listenDLT(User message,
                          @Header(KafkaHeaders.ORIGINAL_TOPIC) String topic,
                          @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                          @Header(KafkaHeaders.OFFSET) long offset){
        LOGGER.info(
                "DLT message from originalTopic={}, partition={}, offset={}, payload={}",
                topic, partition, offset, message
        );


    }
}
