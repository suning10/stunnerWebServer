package com.stunner.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoalEvent implements Serializable {
    private Long id;
    private boolean goal;
    private double accuracy;
    private String zone;
    private String deviceId;
    private LocalDateTime createTime;
}
