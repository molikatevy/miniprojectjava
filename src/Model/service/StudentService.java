package Model.service;

import Model.dto.StudentRequestDto;
import Model.dto.StudentResponseDto;
import Model.dto.StudentUpdateDto;

import java.util.List;

public interface StudentService {
    StudentResponseDto createStudent(StudentRequestDto requestDto);

    List<StudentResponseDto> getAllStudents(int offset, int totalPage);

    int getTotalStudents();

    StudentResponseDto updateById(Long id, StudentUpdateDto updateDto);
    boolean deleteByID(Long id);

}
