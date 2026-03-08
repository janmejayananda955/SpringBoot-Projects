package com.example.studentmgmt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


//used to add new Students
@Data
public class AddStudentRequestDto {

    @NotBlank(message = "Name is required")
    @Size(min = 3,max = 30,message = "Name should be in length of 3 to 30 ")
    private String name;

    @Email
    @NotBlank(message = "Email is required")
    private String email;

}
