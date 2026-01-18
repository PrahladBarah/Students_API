package com.example.Student.Management.System.Controller;

import com.example.Student.Management.System.StudentDTO.DTO;
import com.example.Student.Management.System.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1️⃣ Add Student
    @PostMapping
    public ResponseEntity<DTO> addStudent(@RequestBody DTO studentDto) {
        DTO savedStudent = studentService.addStudent(studentDto);
        return ResponseEntity.status(201).body(savedStudent);
    }

    // 2️⃣ Get Student by ID
    @GetMapping("/{id}")
    public ResponseEntity<DTO> getStudentById(@PathVariable Long id) {
        DTO student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    // 3️⃣ Get All Students
    @GetMapping
    public ResponseEntity<List<DTO>> getAllStudents() {
        List<DTO> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // 4️⃣ Update Student
    @PutMapping("/{id}")
    public ResponseEntity<DTO> updateStudent(@PathVariable Long id, @RequestBody DTO studentDto) {
        DTO updatedStudent = studentService.updateStudent(id, studentDto);
        return ResponseEntity.ok(updatedStudent);
    }

    // 5️⃣ Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }

    // 6️⃣ Get Students with GPA > X
    @GetMapping("/gpa/{min}")
    public ResponseEntity<List<DTO>> getStudentsWithGpaGreaterThan(@PathVariable double min) {
        List<DTO> students = studentService.getStudentsWithGpaGreaterThan(min);
        return ResponseEntity.ok(students);
    }

    // 7️⃣ Get Students by Department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<DTO>> getStudentsByDepartment(@PathVariable String department) {
        List<DTO> students = studentService.getStudentsByDepartment(department);
        return ResponseEntity.ok(students);
    }

    // 8️⃣ Get Top N Students
    @GetMapping("/top/{limit}")
    public ResponseEntity<List<DTO>> getTopStudents(@PathVariable int limit) {
        List<DTO> students = studentService.getTopStudents(limit);
        return ResponseEntity.ok(students);
    }
}
