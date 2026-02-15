package com.java.learner.learning.Restapi.service.impl;

import com.java.learner.learning.Restapi.dto.AddStudentRequestDto;
import com.java.learner.learning.Restapi.dto.StudentDto;
import com.java.learner.learning.Restapi.entity.Student;
import com.java.learner.learning.Restapi.repository.StudentRepository;
import com.java.learner.learning.Restapi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudents(){
        List<Student> students = studentRepository.findAll();
        return students.stream().map(student-> modelMapper.map(student, StudentDto.class)).toList();
    }

    public StudentDto getStudentById(Long id){
        Student student =  studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student doesn not find:" +id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteAStudents(Long id) {
        if(!studentRepository.existsById(id)){
            throw  new IllegalArgumentException("Student id does not found: "+id);
        }
        studentRepository.deleteById(id);
    }
}
