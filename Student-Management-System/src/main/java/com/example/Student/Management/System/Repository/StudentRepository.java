package com.example.Student.Management.System.Repository;

import com.example.Student.Management.System.Entity.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<student,Long> {
}
