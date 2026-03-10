package com.stunner.mapper;

import com.stunner.entity.GoalEvent;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GoalMapper {

    /**
     * Inserts a goal event record into the database.
     *
     * @param event the goal event to insert
     */
    void insert(GoalEvent event);
}
