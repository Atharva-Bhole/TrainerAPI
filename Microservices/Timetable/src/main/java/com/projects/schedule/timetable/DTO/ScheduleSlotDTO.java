package com.projects.schedule.timetable.DTO;

import lombok.Data;
import lombok.Getter;

import java.util.UUID;


@Data
public class ScheduleSlotDTO {
    private UUID id;
    private String day;
    private String timeRange;
    private UUID courseId;
    private UUID moduleId;
    private UUID trainerId;
}
