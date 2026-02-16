package com.assignment.controller.student;

import com.assignment.model.student.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(1L, "Daniella", "Ineza", "daniella@example.com", "Computer Science", 3.8));
        students.add(new Student(2L, "Alice", "Smith", "alice@example.com", "Mathematics", 3.4));
        students.add(new Student(3L, "Bob", "Jones", "bob@example.com", "Computer Science", 3.6));
        students.add(new Student(4L, "Charlie", "Brown", "charlie@example.com", "Physics", 3.2));
        students.add(new Student(5L, "Eve", "Wilson", "eve@example.com", "Computer Science", 3.9));
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/major/{major}")
    public List<Student> getStudentsByMajor(@PathVariable String major) {
        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
    }

    @GetMapping("/filter")
    public List<Student> filterStudentsByGpa(@RequestParam Double gpa) {
        return students.stream()
                .filter(s -> s.getGpa() >= gpa)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
        students.add(student);
        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, @RequestBody Student studentDetails) {
        for (Student s : students) {
            if (s.getStudentId().equals(studentId)) {
                s.setFirstName(studentDetails.getFirstName());
                s.setLastName(studentDetails.getLastName());
                s.setEmail(studentDetails.getEmail());
                s.setMajor(studentDetails.getMajor());
                s.setGpa(studentDetails.getGpa());
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
