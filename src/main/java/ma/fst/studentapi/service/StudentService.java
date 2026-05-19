package ma.fst.studentapi.service;

import ma.fst.studentapi.dto.*;
import ma.fst.studentapi.entity.Student;
import ma.fst.studentapi.exception.ResourceNotFoundException;
import ma.fst.studentapi.mapper.StudentMapper;
import ma.fst.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository r, StudentMapper m) {
        this.studentRepository = r;
        this.studentMapper = m;
    }

    public StudentResponseDTO addStudent(StudentRequestDTO dto) {
        return studentMapper.toResponseDTO(studentRepository.save(studentMapper.toEntity(dto)));
    }

    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll().stream().map(studentMapper::toResponseDTO).toList();
    }

    public StudentResponseDTO getStudentById(Long id) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable : " + id));
        return studentMapper.toResponseDTO(s);
    }

    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable : " + id));
        studentMapper.updateEntityFromDTO(dto, s);
        return studentMapper.toResponseDTO(studentRepository.save(s));
    }

    public void deleteStudent(Long id) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable : " + id));
        studentRepository.delete(s);
    }
}