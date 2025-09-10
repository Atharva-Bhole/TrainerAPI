package com.microservice.courseservice.courseservice.DTO;


import lombok.Getter;
import lombok.Setter;

public record CourseRequest(String name, String description) {}
