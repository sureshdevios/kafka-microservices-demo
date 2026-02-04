package listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumerB {
    @KafkaListener(topics = "demo-topic", groupId = "group-b")
    public void consume(String message) {
        System.out.println("Consumer B received: " + message);
    }
}
