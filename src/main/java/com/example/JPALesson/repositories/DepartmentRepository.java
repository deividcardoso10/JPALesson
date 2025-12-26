package com.example.JPALesson.repositories;

import com.example.JPALesson.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
