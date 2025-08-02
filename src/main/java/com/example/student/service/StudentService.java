package com.example.student.service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Lấy tất cả sinh viên (không phân trang)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Lấy sinh viên có phân trang và tìm kiếm
    public Page<Student> getStudents(String keyword, Pageable pageable) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return studentRepository.findByNameContainingIgnoreCase(keyword.trim(), pageable);
        } else {
            return studentRepository.findAll(pageable);
        }
    }

    // Lấy sinh viên theo ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Tạo mới sinh viên
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    // Lưu sinh viên (dùng chung cho create/update)
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Cập nhật sinh viên
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(updatedStudent.getName());
            existing.setPhone(updatedStudent.getPhone());
            existing.setEmail(updatedStudent.getEmail());
            existing.setDob(updatedStudent.getDob());
            existing.setMajor(updatedStudent.getMajor());
            existing.setGpa(updatedStudent.getGpa());
            return studentRepository.save(existing);
        }
        return null;
    }

    // Xoá sinh viên
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
