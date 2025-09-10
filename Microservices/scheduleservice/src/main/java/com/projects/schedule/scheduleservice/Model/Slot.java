package com.projects.schedule.scheduleservice.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
public class Slot {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String dayOfWeek;
    private String timeRange;

    private UUID moduleId;
    private UUID trainerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_id")
    private Schedule schedule;

}
