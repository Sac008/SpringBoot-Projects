package com.example.demo.services;

import com.example.demo.dtos.QuestionFeedDto;
import com.example.demo.mapper.QuestionMapper;
import com.example.demo.utils.CursorUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.data.redis.connection.Limit;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import org.springframework.data.domain.Range;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedService implements IFeedService {

    private final ReactiveRedisTemplate<String , Object> redisTemplate;
    private static final int MAX_POSTS = 15;
    private static final long POST__TTL_HOURS = 1;

    private final ObjectMapper objectMapper;


    @Override
    public void generateFeed(String userId, QuestionFeedDto questionFeed) {
        String key = "questionFeed:" + userId;
        String postKey = key + ":post:" + questionFeed.getId();

        System.out.println(questionFeed.getCreatedAt());

        double score = questionFeed.getCreatedAt()
                .atZone(ZoneOffset.UTC)  // or ZoneId.systemDefault()
                .toInstant()
                .toEpochMilli();

        redisTemplate.opsForZSet()
                .add(key, questionFeed.getId(), score)
                        .then(redisTemplate.opsForZSet().size(key)
                                .flatMap(size -> {
                                    if (size > MAX_POSTS) {
                                        long removeCount = size - MAX_POSTS;
                                        Range<Long> range = Range.of(
                                                Range.Bound.inclusive(0L),
                                                Range.Bound.inclusive(removeCount - 1)
                                        );
                                        return redisTemplate.opsForZSet().removeRange(key, range);
                                    }
                                    return Mono.empty();
                                }))
                .then(redisTemplate.opsForValue()
                        .set(postKey, questionFeed, Duration.ofHours(POST__TTL_HOURS)))
                .subscribe((data) -> System.out.println("Feed set in cache successfully"));
    }

    @Override
    public Flux<QuestionFeedDto> getFeed(String userId, List<String> followingsIds , String cursorValue , int limit) {
        boolean isValidCursor = CursorUtils.isValidCursor(cursorValue);

        boolean newerPost = false;

        double max = isValidCursor ?
                LocalDateTime.parse(cursorValue)
                        .atZone(ZoneOffset.UTC)
                        .toInstant()
                        .toEpochMilli()
                :(newerPost ? 0 : Double.POSITIVE_INFINITY);

        double min = 0;

        Range<Double> range;

        if(newerPost) {
            min = max + 1;
            max = Double.POSITIVE_INFINITY;
            range = Range.open(min , max);
        }
        else {
            min = 0;
            max = max ;
            range = Range.closed(min , max);
        }

//        System.out.println(max + " max and min  " + min);



        return Flux.fromIterable(followingsIds)
                .flatMap(followedUserId -> {
                    String feedKey = "questionFeed:" + followedUserId;
                    System.out.println(feedKey + "  feed key ");
                    return redisTemplate.opsForZSet()
                            .reverseRangeByScore(feedKey, range , Limit.limit().count(limit))
                            .flatMap(postId -> {
                                System.out.println("Post id: " + postId);
                                String postKey = feedKey + ":post:" + postId;
                                return redisTemplate.opsForValue()
                                        .get(postKey)
                                        .map(value -> objectMapper.convertValue(value, QuestionFeedDto.class));
                            });
                })
                .sort((a, b) -> Long.compare(
                        b.getCreatedAt().atZone(ZoneOffset.UTC).toInstant().toEpochMilli(),
                        a.getCreatedAt().atZone(ZoneOffset.UTC).toInstant().toEpochMilli()
                ))
                .take(limit);
    }
}
