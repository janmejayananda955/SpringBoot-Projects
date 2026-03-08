package com.example.studentmgmt.service;

import com.example.studentmgmt.dto.AddStudentRequestDto;
import com.example.studentmgmt.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteAStudentById(Long id);

    StudentDto updateStudentById(Long id,AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudentById(Long id, Map<String, Object> updates);
}
