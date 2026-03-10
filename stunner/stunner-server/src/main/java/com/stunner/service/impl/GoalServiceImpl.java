package com.stunner.service.impl;

import com.alibaba.fastjson.JSON;
import com.stunner.entity.GoalEvent;
import com.stunner.mapper.GoalMapper;
import com.stunner.service.GoalService;
import com.stunner.websocket.GoalWebSocket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class GoalServiceImpl implements GoalService {

    @Autowired
    private GoalMapper goalMapper;

    @Override
    public void handleGoalEvent(GoalEvent event) {
        event.setCreateTime(LocalDateTime.now());

        goalMapper.insert(event);

        GoalWebSocket.broadcast(JSON.toJSONString(event));
    }
}
