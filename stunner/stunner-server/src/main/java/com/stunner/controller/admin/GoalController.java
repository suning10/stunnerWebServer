package com.stunner.controller.admin;

import com.stunner.entity.GoalEvent;
import com.stunner.result.Result;
import com.stunner.service.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/goal")
public class GoalController {

    @Autowired
    private GoalService goalService;

    @PostMapping("/goal-event")
    public Result receiveGoalEvent(@RequestBody GoalEvent event) {
        goalService.handleGoalEvent(event);
        return Result.success();
    }
}
