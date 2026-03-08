package com.example.studentmgmt.service.impl;

import com.example.studentmgmt.dto.AddStudentRequestDto;
import com.example.studentmgmt.dto.StudentDto;
import com.example.studentmgmt.entity.Student;
import com.example.studentmgmt.repository.StudentRepository;
import com.example.studentmgmt.service.StudentService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();

       // Convert student db data to Dto
      /* List<StudentDto> studentDtoList = new ArrayList<>();
                for (Student student : students) {
                    StudentDto studentDto = new StudentDto(student.getId(), student.getName(), student.getEmail());
                    studentDtoList.add(studentDto);
                }
        List<StudentDto> studentDtoList =
        */

        return students
                .stream()
                .map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail()))
                .toList();
    }


    @Override
    public StudentDto getStudentById(Long id){
        Student student = studentRepository
                .findById(id)
                .orElseThrow(() ->new IllegalArgumentException("Invalid id "+ id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto ,Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student ,StudentDto.class);
    }

    @Override
    public void deleteAStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("No Id found" + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudentById(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository
                .findById(id)
                .orElseThrow(()->new IllegalArgumentException("Student not found by Id " + id));
        //if found
        modelMapper.map(addStudentRequestDto ,student);
        student = studentRepository.save(student);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudentById(Long id, Map<String, Object> updates) {
        Student student = studentRepository
                .findById(id)
                .orElseThrow(()->new IllegalArgumentException("Student not found by Id to do PartialUpdate " + id));
        //if found
        updates.forEach((field ,value) ->{
            System.out.println(field);
            switch (field){
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("field is not supported"+id);

            }
        });
        return modelMapper.map(studentRepository.save(student) ,StudentDto.class);
    }


}
