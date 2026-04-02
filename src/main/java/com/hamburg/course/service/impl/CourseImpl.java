package com.hamburg.course.service.impl;

import com.hamburg.course.dto.CourseRequest;
import com.hamburg.course.dto.CourseResponse;
import com.hamburg.course.entity.CourseEntity;
import com.hamburg.course.repo.CourseRepo;
import com.hamburg.course.service.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseImpl implements CourseService {

    private final CourseRepo repo;

    @Override
    public CourseResponse saveCourse(CourseRequest request) {

        CourseEntity course = new CourseEntity();

        course.setCourseName(request.getCourseName());
        course.setNumbOfStudents(request.getNumbOfStudents());

        CourseEntity save = repo.save(course);

        CourseResponse courseResponse = new CourseResponse();

        courseResponse.setCourseName(save.getCourseName());
        course.setNumbOfStudents(save.getNumbOfStudents());

        return courseResponse;
    }

    @Override
    public CourseResponse getById(Long id) {

        CourseEntity course = repo.findById(id).orElseThrow();

        CourseResponse courseResponse = new CourseResponse();

        courseResponse.setCourseName(course.getCourseName());
        courseResponse.setNumbOfStudents(course.getNumbOfStudents());

        return courseResponse;
    }

    @Override
    public List<CourseResponse> getAll() {
        List<CourseEntity> all = repo.findAll();

        CourseResponse courseResponse = new CourseResponse();

        List<CourseResponse> list = all.stream().map(courseEntity
                -> new CourseResponse(courseEntity.getCourseName(),
                courseEntity.getNumbOfStudents())).toList();

        return list;
    }

    @Override
    public String deleteById(Long id) {

        repo.deleteById(id);

        return "Deleted successfully!";
    }

    @Override
    public CourseResponse updateById(Long id, CourseRequest request) {

        CourseEntity course = repo.findById(id).orElseThrow();

        course.setCourseName(request.getCourseName());
        course.setNumbOfStudents(request.getNumbOfStudents());

        repo.save(course);

        CourseResponse courseResponse=new CourseResponse();

        courseResponse.setCourseName(course.getCourseName());
        courseResponse.setNumbOfStudents(course.getNumbOfStudents());

        return courseResponse;
    }
}
