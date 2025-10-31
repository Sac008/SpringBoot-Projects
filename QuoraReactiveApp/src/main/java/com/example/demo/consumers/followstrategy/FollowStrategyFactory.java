package com.example.demo.consumers.followstrategy;

import com.example.demo.enums.FollowEnums;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class FollowStrategyFactory {

    private final Map<FollowEnums , FollowHandler> strategies = new HashMap<>();

    public FollowStrategyFactory(List<FollowHandler> followHandlerList) {
        followHandlerList.forEach(strategy -> {
            if(strategy instanceof FollowUserHandler) {
                strategies.put(FollowEnums.USER , strategy);
            }
            else if(strategy instanceof FollowGenreHandler) {
                strategies.put(FollowEnums.GENRE , strategy);
            }
        });
    }

    public FollowHandler getStrategy(FollowEnums followEnum) {
        return strategies.get(followEnum);
    }
}
