package com.example.Student.Management.System.Service;

import com.example.Student.Management.System.Entity.student;
import com.example.Student.Management.System.Mapper.mapper;
import com.example.Student.Management.System.Repository.StudentRepository;
import com.example.Student.Management.System.StudentDTO.DTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public DTO addStudent(DTO dto) {
        student entity = mapper.mapToStudent(dto);
        student saved = repository.save(entity);
        return mapper.mapTODto(saved);
    }

    @Override
    public DTO getStudentById(Long id) {
        student s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return mapper.mapTODto(s);
    }

    @Override
    public List<DTO> getAllStudents() {
        return repository.findAll()
                .stream()
                .map(mapper::mapTODto)
                .toList();
    }

    @Override
    public DTO updateStudent(Long id, DTO dto) {
        student existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setName(dto.getName());
        existing.setDepartment(dto.getDepartment());
        existing.setGpa(dto.getGpa());
        existing.setYear(dto.getYear());

        return mapper.mapTODto(repository.save(existing));
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    // ===========================
    // New Methods Implementation
    // ===========================

    @Override
    public List<DTO> getStudentsWithGpaGreaterThan(double minGpa) {
        return repository.findAll()
                .stream()
                .filter(s -> s.getGpa() > minGpa)
                .map(mapper::mapTODto)
                .toList();
    }

    @Override
    public List<DTO> getStudentsByDepartment(String department) {
        return repository.findAll()
                .stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .map(mapper::mapTODto)
                .toList();
    }

    @Override
    public List<DTO> getTopStudents(int limit) {
        return repository.findAll()
                .stream()
                .sorted((s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa())) // Descending GPA
                .limit(limit)
                .map(mapper::mapTODto)
                .toList();
    }
}

