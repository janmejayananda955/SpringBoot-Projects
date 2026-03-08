package com.example.studentmgmt.controller;

// Basically it helps to create Student Related API
// And it by default return JSON

import com.example.studentmgmt.dto.AddStudentRequestDto;
import com.example.studentmgmt.dto.StudentDto;
import com.example.studentmgmt.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;


    @GetMapping
    public ResponseEntity<List<StudentDto>> getStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable Long id){
//        return ResponseEntity.ok().body(studentService.getStudentById(id));
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentService.createNewStudent(addStudentRequestDto));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAStudent(@PathVariable Long id){
        studentService.deleteAStudentById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudentById(@PathVariable Long id
            ,@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){

        return ResponseEntity.ok(studentService.updateStudentById(id ,addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudentById(@PathVariable Long id , @RequestBody @Valid Map<String ,Object> updates){
        return ResponseEntity.ok(studentService.updatePartialStudentById(id,updates));
    }
}
