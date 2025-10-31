package com.example.demo.consumers;

import com.example.demo.config.kafka.FollowTopic;
import com.example.demo.config.kafka.ViewCountTopic;
import com.example.demo.consumers.followstrategy.FollowHandler;
import com.example.demo.consumers.followstrategy.FollowStrategyFactory;
import com.example.demo.events.FollowEvent;
import com.example.demo.events.ViewCountEvent;
import com.example.demo.repositories.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaEventConsumer {

    private final QuestionRepository questionRepository;

    private final FollowStrategyFactory followStrategyFactory;

    @KafkaListener(
            topics = ViewCountTopic.TOPIC_NAME,
            groupId = "viewcount-and-follow-consumer",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleViewCount(ViewCountEvent viewCountEvent) {
        questionRepository.findById(viewCountEvent.getTargetId())
                .flatMap(question -> {
                    Integer viewCount = question.getViews();
                    question.setViews(viewCount == null ? 0 :question.getViews() + 1);
                    return questionRepository.save(question);
                }).subscribe(updatedQuestion -> System.out.println("View count incremented for the question: " + updatedQuestion.getId())
                  , error -> {
                        System.out.println("Error incrementing view count for question: " + error.getMessage());
                });
    }

    @KafkaListener(
            topics = FollowTopic.TOPIC_NAME,
            groupId = "viewcount-and-follow-topic",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleFollowGeneric(FollowEvent followEvent) {
        FollowHandler genericFollowHandler = this.followStrategyFactory.getStrategy(followEvent.getTargetType());
        genericFollowHandler.handleFollow(followEvent);
    }
}
