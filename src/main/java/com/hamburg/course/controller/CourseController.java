package com.hamburg.course.controller;

import com.hamburg.course.dto.CourseRequest;
import com.hamburg.course.dto.CourseResponse;
import com.hamburg.course.service.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService service;

    @PostMapping
    public CourseResponse saveStudent(@RequestBody CourseRequest request){
      return service.saveCourse(request);
    }

    @GetMapping("/{id}")
    public CourseResponse getById(@PathVariable Long id){
       return service.getById(id);
    }

    @GetMapping()
    public List<CourseResponse> getAll(){
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id){
       return service.deleteById(id);
    }

    @PutMapping("/{id}")
    public CourseResponse updateById(@PathVariable Long id,@RequestBody CourseRequest request){
       return service.updateById( id,request);
    }
}
