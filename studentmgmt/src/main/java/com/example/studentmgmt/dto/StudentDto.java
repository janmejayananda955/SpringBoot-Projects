package com.example.studentmgmt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//it helps to interact with Presentation layer(Which is "Controller") to Service layer(service)
@Data
@AllArgsConstructor
@NoArgsConstructor

public class StudentDto {

    private long id;
    private String name;
    private String email;

}
