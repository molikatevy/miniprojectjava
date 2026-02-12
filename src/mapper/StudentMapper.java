package mapper;

import Model.dto.StudentRequestDto;
import Model.dto.StudentResponseDto;
import Model.dto.StudentUpdateDto;
import Model.entities.Student;

public class StudentMapper {
   public Student fromStudentRequestDto(StudentRequestDto requestDto){
       assert requestDto.gender() != null;
       return new Student(
               requestDto.fullName(),
               Student.Gender.valueOf(requestDto.gender().toUpperCase()),
               requestDto.dateOfBirth()
       );
    }

    public StudentResponseDto toStudentResponse(Student student){
       return StudentResponseDto.builder()
               .id(student.getId())
               .fullName(student.getFullName())
               .gender(student.getGender().toString())
               .dateofbirth(student.getDateOfBirth())
               .build();
    }

    public Student fromStudentUpdate(Long id,StudentUpdateDto updateDto){
       return new Student(
               updateDto.fullName(),
               updateDto.id()
       );
    }
}

