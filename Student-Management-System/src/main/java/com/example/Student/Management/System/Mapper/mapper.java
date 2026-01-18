package com.example.Student.Management.System.Mapper;

import com.example.Student.Management.System.Entity.student;
import com.example.Student.Management.System.StudentDTO.DTO;

public class mapper {
    public static student mapToStudent(DTO studentDTO){
        student Student=new student(
                studentDTO.getId(),
                studentDTO.getName(),
                studentDTO.getDepartment(),
                studentDTO.getGpa(),
                studentDTO.getYear());

        return Student;

    }
public static DTO mapTODto(student Student){
      DTO studentDto=new DTO(
              Student.getId(),
              Student.getName(),
              Student.getDepartment(),
              Student.getGpa(),
              Student.getYear());
      return studentDto;
}
}
