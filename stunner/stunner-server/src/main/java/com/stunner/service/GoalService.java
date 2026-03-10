package com.stunner.service;

import com.stunner.entity.GoalEvent;

public interface GoalService {

    /**
     * Receives a goal event from the device, saves it to the database,
     * and broadcasts it to all connected WebSocket clients.
     *
     * @param event the goal event sent by the goal device
     */
    void handleGoalEvent(GoalEvent event);
}
