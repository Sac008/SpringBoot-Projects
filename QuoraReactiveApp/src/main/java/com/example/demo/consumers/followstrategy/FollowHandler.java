package com.example.demo.consumers.followstrategy;

import com.example.demo.events.FollowEvent;
import com.example.demo.models.QuoraUser;
import reactor.core.publisher.Mono;

public interface FollowHandler {

    void handleFollow(FollowEvent followEvent);

}
