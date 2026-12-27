package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Dto.Request.StudentRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.StudentResponseDTO;
import com.example.LibraryManagementSystem.Entity.Student;
import com.example.LibraryManagementSystem.Repository.StudentRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    @Transactional
    public StudentResponseDTO createStudent(StudentRequestDTO req) {

        Student student = new Student();

        student.setName(req.getName());
        student.setEmail(req.getEmail());
        student.setPhone(req.getPhone());

        Student savedStudent = studentRepository.save(student);

        return mapToResponse(savedStudent);
    }

    public StudentResponseDTO getStudentById(Long id) {

        Student student = findStudentById(id);

        return mapToResponse(student);
    }

    public List<StudentResponseDTO> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional
    public StudentResponseDTO updateStudent(
            Long id,
            StudentRequestDTO req) {

        Student student = findStudentById(id);

        student.setName(req.getName());
        student.setEmail(req.getEmail());
        student.setPhone(req.getPhone());

        Student updatedStudent = studentRepository.save(student);

        return mapToResponse(updatedStudent);
    }

    @Transactional
    public void deleteStudent(Long id) {

        Student student = findStudentById(id);

        studentRepository.delete(student);
    }

    private Student findStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found with id: " + id
                ));
    }

    private StudentResponseDTO mapToResponse(Student student) {

        StudentResponseDTO response = new StudentResponseDTO();

        response.setId(student.getId());
        response.setName(student.getName());
        response.setEmail(student.getEmail());
        response.setPhone(student.getPhone());

        return response;
    }
}
