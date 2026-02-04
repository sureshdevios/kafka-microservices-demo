package listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumerA {
    @KafkaListener(topics = "demo-topic", groupId = "group-a")
    public void consume(String message) {
        System.out.println("Consumer A received: " + message);
    }
}
