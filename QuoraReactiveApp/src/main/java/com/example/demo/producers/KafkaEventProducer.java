package com.example.demo.producers;

import com.example.demo.config.kafka.FollowTopic;
import com.example.demo.config.kafka.ViewCountTopic;
import com.example.demo.events.FollowEvent;
import com.example.demo.events.ViewCountEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class KafkaEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishViewCountEvent(ViewCountEvent viewCountEvent) {
        kafkaTemplate.send(ViewCountTopic.TOPIC_NAME, viewCountEvent.getTargetId() , viewCountEvent)
                .whenComplete((result , err) -> {
                    if(err != null) {
                        System.out.println(err.getMessage());
                    }
                });
    }

    public CompletableFuture<SendResult<String, Object>> publishFollowing(FollowEvent followEvent) {
        return kafkaTemplate.send(FollowTopic.TOPIC_NAME , followEvent.getTargetId() , followEvent);
    }
}
