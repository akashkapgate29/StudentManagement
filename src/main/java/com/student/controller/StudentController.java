package com.student.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.student.model.Student;
import com.student.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	@Autowired
	private StudentService studentService;

	 @GetMapping("/list")
	    public ResponseEntity<List<Student>> getAllStudents() {
	        return ResponseEntity.ok(studentService.getAllStudents());
	    }
	 
	    // GET student by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
	        return ResponseEntity.ok(studentService.getStudentById(id));
	    }
	 
	    // POST create student
//	    @PostMapping
//	    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
//	        return new ResponseEntity<>(studentService.createStudent(student), HttpStatus.CREATED);
//	    }
	 
	    // PUT update student
	    @PutMapping("/{id}")
	    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
	                                                  @Valid @RequestBody Student studentDetails) {
	        return ResponseEntity.ok(studentService.updateStudent(id, studentDetails));
	    }
	 
	    // DELETE student
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
	        studentService.deleteStudent(id);
	        return ResponseEntity.noContent().build();
	    }
	}

