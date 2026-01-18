package com.example.Student.Management.System.Service;

import com.example.Student.Management.System.StudentDTO.DTO;

import java.util.List;

public interface StudentService {

    DTO addStudent(DTO dto);

    DTO getStudentById(Long id);

    List<DTO> getAllStudents();

    DTO updateStudent(Long id, DTO dto);

    void deleteStudent(Long id);

    // New Methods
    List<DTO> getStudentsWithGpaGreaterThan(double minGpa);

    List<DTO> getStudentsByDepartment(String department);

    List<DTO> getTopStudents(int limit);
}

