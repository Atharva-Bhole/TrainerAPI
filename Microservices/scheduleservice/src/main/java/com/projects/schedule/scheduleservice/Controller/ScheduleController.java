package com.projects.schedule.scheduleservice.Controller;

import com.projects.schedule.scheduleservice.Model.Schedule;
import com.projects.schedule.scheduleservice.Model.Slot;
import com.projects.schedule.scheduleservice.Service.ScheduleService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {
    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ResponseEntity<Schedule> createBlankSchedule(@RequestParam("weekStart") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate weekStart){
        return ResponseEntity.ok(scheduleService.createBlankSchedule(weekStart));
    }

    @PutMapping("/slot/{slotId}")
    public ResponseEntity<Slot> allocateSlot(@PathVariable UUID slotId, @RequestParam UUID trainerId, @RequestParam UUID moduleId){
        return ResponseEntity.ok(scheduleService.allocateSlot(slotId, trainerId, moduleId));
    }

    @GetMapping("/{scheduleId}")
    public ResponseEntity<Schedule> getSchedule(@PathVariable UUID scheduleId){
        return ResponseEntity.ok(scheduleService.getSchedule(scheduleId));
    }
}
