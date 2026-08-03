package com.tsola2002.mockitoapp;

public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public String getStudentName(int id){
        Student student = repository.findStudentById(id);
        if (student == null) {
            return "Student Not Found";
        }
        return student.getName();
    }
}
