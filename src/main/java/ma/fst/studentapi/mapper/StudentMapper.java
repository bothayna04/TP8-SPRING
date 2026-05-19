package ma.fst.studentapi.mapper;

import ma.fst.studentapi.dto.*;
import ma.fst.studentapi.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequestDTO dto) {
        Student s = new Student();
        s.setFirstName(dto.firstName());
        s.setLastName(dto.lastName());
        s.setEmail(dto.email());
        s.setMajor(dto.major());
        s.setAge(dto.age());
        return s;
    }

    public StudentResponseDTO toResponseDTO(Student s) {
        return new StudentResponseDTO(s.getId(), s.getFirstName(),
                s.getLastName(), s.getEmail(), s.getMajor(), s.getAge());
    }

    public void updateEntityFromDTO(StudentRequestDTO dto, Student s) {
        s.setFirstName(dto.firstName());
        s.setLastName(dto.lastName());
        s.setEmail(dto.email());
        s.setMajor(dto.major());
        s.setAge(dto.age());
    }
}