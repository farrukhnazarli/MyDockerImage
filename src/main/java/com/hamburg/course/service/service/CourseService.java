package com.hamburg.course.service.service;

import com.hamburg.course.dto.CourseRequest;
import com.hamburg.course.dto.CourseResponse;

import java.util.List;

public interface CourseService {

    CourseResponse saveCourse(CourseRequest request);
    CourseResponse getById(Long id);
    List<CourseResponse> getAll();
    String deleteById(Long id);
    CourseResponse updateById(Long id,CourseRequest request);


}
