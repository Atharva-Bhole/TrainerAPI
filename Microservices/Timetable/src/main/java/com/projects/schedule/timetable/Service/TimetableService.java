package com.projects.schedule.timetable.Service;

import com.projects.schedule.timetable.Clients.CourseClient;
import com.projects.schedule.timetable.Clients.EnrollmentClient;
import com.projects.schedule.timetable.Clients.ScheduleClient;
import com.projects.schedule.timetable.Clients.UserClient;
import com.projects.schedule.timetable.DTO.ScheduleSlotDTO;
import com.projects.schedule.timetable.DTO.TimetableSlotDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TimetableService {
    private final EnrollmentClient enrollmentClient;
    private final ScheduleClient scheduleClient;
    private final CourseClient courseClient;
    private final UserClient userClient;

    public TimetableService(EnrollmentClient enrollmentClient,
                            ScheduleClient scheduleClient,
                            CourseClient courseClient,
                            UserClient userClient) {
        this.enrollmentClient = enrollmentClient;
        this.scheduleClient = scheduleClient;
        this.courseClient = courseClient;
        this.userClient = userClient;
    }

    @Cacheable(value = "studentTimetable", key = "#studentId")
    public List<TimetableSlotDTO> buildStudentTimetable(Long studentId) {
        List<Long> courseIds = enrollmentClient.getStudentCourses(studentId);
        if (courseIds == null || courseIds.isEmpty()) return List.of();

        List<ScheduleSlotDTO> slots = scheduleClient.findSlotsByCourseIds(courseIds);
        if (slots == null || slots.isEmpty()) return List.of();

        List<TimetableSlotDTO> timetable = new ArrayList<>();
        for (ScheduleSlotDTO s : slots) {
            TimetableSlotDTO t = new TimetableSlotDTO();
            t.setDay(s.getDay());
            t.setTimeSlot(s.getTimeRange());
            t.setCourseName(courseClient.getCourseName(s.getCourseId()));
            t.setModuleName(courseClient.getModuleName(s.getCourseId(), s.getModuleId()));
            t.setTrainerName(userClient.getTrainerName(s.getTrainerId()));
            timetable.add(t);
        }
        return timetable;
    }
}
