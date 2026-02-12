package Model.DAO;

import Model.dto.StudentRequestDto;
import Model.entities.Student;

import java.util.Arrays;
import java.util.List;

public interface StudentDao {
    Student save(Student student);
    List<Student> getAll(int offset, int limit);
    int count();
    Student getById(Long id);
    Student updateById(Long id, StudentRequestDto student);
    boolean removeById(Long id);


    ;
}
