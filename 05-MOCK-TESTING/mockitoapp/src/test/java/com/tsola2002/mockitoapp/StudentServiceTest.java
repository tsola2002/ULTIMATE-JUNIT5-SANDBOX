package com.tsola2002.mockitoapp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    // mockito creates a fake repository object
    @Mock
    StudentRepository studentRepository;

    // this injects mocked repository object into real service object
    @InjectMocks
    StudentService service;

    @Test
    void getStudentName() {

        Student student =  new Student(1, "John");
        // call method and return fake student object
        when(studentRepository.findStudentById(1))
                .thenReturn(student);

        // retrive student record and extract the student name
        String result = service.getStudentName(1);
        assertEquals("John", result);
        verify(studentRepository).findStudentById(1);
    }
}