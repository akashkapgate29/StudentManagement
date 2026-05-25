package com.student.service;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.student.model.Student;
import com.student.repository.StudentRepository;





@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;

	 public List<Student> getAllStudents() {
	        return studentRepository.findAll();
	    }

	 public Student getStudentById(Long id) {
	        return studentRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
	    }

//	 public Student createStudent(Student student) {
//	        if (studentRepository.existsByEmail(student.getEmail())) {
//	            throw new RuntimeException("Student with email " + student.getEmail() + " already exists");
//	        }
//	        return studentRepository.save(student);
//	    }
	 
	 
	 public Student createStudent(Student student) {
		    if (studentRepository.existsByEmail(student.getEmail())) {
		        throw new RuntimeException("Student with email " + student.getEmail() + " already exists");
		    }
		    return studentRepository.save(student);
		}

	 public Student updateStudent(Long id, Student studentDetails) {
	        Student student = getStudentById(id);
	        student.setFirstName(studentDetails.getFirstName());
	        student.setLastName(studentDetails.getLastName());
	        student.setEmail(studentDetails.getEmail());
	        student.setCourse(studentDetails.getCourse());
	        student.setGrade(studentDetails.getGrade());
	        return studentRepository.save(student);
	    }

	 public void deleteStudent(Long id) {
		Student student = getStudentById(id);
		studentRepository.delete(student);
	 }

	

	 

	

}
