package Model.service;

import Model.DAO.StudentDao;
import Model.dto.StudentRequestDto;
import Model.dto.StudentResponseDto;
import Model.dto.StudentUpdateDto;
import Model.entities.Student;
import excaption.StudentException;
import mapper.StudentMapper;

import java.time.LocalDate;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private final StudentDao dao;
    private final StudentMapper mapper;

    public StudentServiceImpl(StudentDao dao, StudentMapper mapper){
        this.dao = dao;
        this.mapper = mapper;
    }

    @Override
    public StudentResponseDto createStudent(StudentRequestDto requestDto) {
        if(requestDto.fullName().isBlank()){
            throw new StudentException("Name can't be blank");
        }
        if (requestDto.dateOfBirth().isAfter(LocalDate.now().minusDays(4))){
            throw new StudentException("Student hasn't born yet");
        }
        Student student = mapper.fromStudentRequestDto(requestDto);
        Student saveStudent = dao.save(student);
        return mapper.toStudentResponse(saveStudent);
    }

    @Override
    public List<StudentResponseDto> getAllStudents(int offset, int pageSize) {
        return dao.getAll(offset,pageSize)
                .stream()
                .skip(0)
                .limit(pageSize)
                .map(mapper::toStudentResponse)
                .toList();
    }

    @Override
    public int getTotalStudents() {
        return dao.count();
    }


    @Override
    public StudentResponseDto updateById(Long id,  StudentUpdateDto updateDto) {
        Student student = mapper.fromStudentUpdate(id,updateDto);
        Student saveStudent = dao.save(student);
        return mapper.toStudentResponse(saveStudent);
    }


    @Override
    public boolean deleteByID(Long id) {
        return dao.removeById(id) ;
    }


}
