package com.java.learner.learning.Restapi.service;

import com.java.learner.learning.Restapi.dto.AddStudentRequestDto;
import com.java.learner.learning.Restapi.dto.StudentDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents();
    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteAStudents(Long id);
}
