package com.example.JPALesson.repositories;

import com.example.JPALesson.entities.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {

}
