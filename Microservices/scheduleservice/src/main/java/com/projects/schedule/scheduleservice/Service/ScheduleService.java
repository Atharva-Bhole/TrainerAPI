package com.projects.schedule.scheduleservice.Service;

import com.projects.schedule.scheduleservice.Model.Schedule;
import com.projects.schedule.scheduleservice.Model.Slot;
import com.projects.schedule.scheduleservice.Repository.ScheduleRepository;
import com.projects.schedule.scheduleservice.Repository.SlotRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final SlotRepository slotRepository;

    public ScheduleService(ScheduleRepository scheduleRepository, SlotRepository slotRepository) {
        this.scheduleRepository = scheduleRepository;
        this.slotRepository = slotRepository;
    }

    public Schedule createBlankSchedule(LocalDate weekStartDate){
        Schedule schedule = new Schedule();
        schedule.setWeekStartDate(weekStartDate);

        List<Slot> slots = new ArrayList<>();
        String[] timeRanges = {"08:00-11:00", "11:00-14:00", "14:00-17:00", "17:00-20:00"};
        for(DayOfWeek dayOfWeek : DayOfWeek.values()){
            for(String time : timeRanges){
                Slot slot = new Slot();
                slot.setDayOfWeek(dayOfWeek.name());
                slot.setTimeRange(time);
                slot.setSchedule(schedule);
                slots.add(slot);
            }
        }

        schedule.setSlots(slots);
        return scheduleRepository.save(schedule);
    }


    public Slot allocateSlot(UUID slotId, UUID trainerId, UUID moduleId){
        Slot slot = slotRepository.findById(slotId)
                .orElseThrow(()-> new RuntimeException("Slot not found"));
        slot.setTrainerId(trainerId);
        slot.setModuleId(moduleId);
        return slotRepository.save(slot);
    }


    public Schedule getSchedule(UUID scheduleId){
        return scheduleRepository.findById(scheduleId).orElseThrow(()-> new RuntimeException("Schedule not found"));
    }
}
