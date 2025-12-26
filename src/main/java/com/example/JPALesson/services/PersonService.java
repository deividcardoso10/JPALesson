package com.example.JPALesson.services;

import com.example.JPALesson.dto.PersonDTO;
import com.example.JPALesson.dto.PersonDepartmentDTO;
import com.example.JPALesson.entities.Department;
import com.example.JPALesson.entities.Person;
import com.example.JPALesson.repositories.DepartmentRepository;
import com.example.JPALesson.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Transactional
    public PersonDepartmentDTO insert(PersonDepartmentDTO dto) {

        Person entity = new Person();
        entity.setName(dto.getName());
        entity.setSalary(dto.getSalary());

        Department dept = departmentRepository.getReferenceById(dto.getDepartment().getId());
        //Department dept = new Department();
        //dept.setId(dto.getDepartment().getId());
        entity.setDepartment(dept);

        entity = personRepository.save(entity);

        return new PersonDepartmentDTO(entity);
    }

    @Transactional
    public PersonDTO insert(PersonDTO dto) {

        Person entity = new Person();
        entity.setName(dto.getName());
        entity.setSalary(dto.getSalary());

        Department dept = departmentRepository.getReferenceById(dto.getDepartmentId());
        //Department dept = new Department();
        //dept.setId(dto.getDepartmentId());
        entity.setDepartment(dept);

        entity = personRepository.save(entity);

        return new PersonDTO(entity);
    }


}
