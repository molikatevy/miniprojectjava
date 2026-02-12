package Model.DAO;

import Model.dto.StudentRequestDto;
import Model.entities.Student;
import database.StudentDb;

import java.util.List;

public class StudentDaoImpl implements StudentDao{
    private final StudentDb studentDb;

    public StudentDaoImpl(StudentDb studentDb){
        this.studentDb = studentDb;
    }

    @Override
    public Student save(Student student) {
        studentDb.getStudentList().add(student);
        return student;

    }

    @Override
    public List<Student> getAll(int offset,int limit) {
        List<Student> students = studentDb.getStudentList();

        if (offset >= students.size()) {
            return List.of();
        }

        int end = Math.min(offset + limit, students.size());
        return students.subList(offset, end);
    }

    @Override
    public int count() {
        return studentDb.getStudentList().size();
    }

    @Override
    public Student getById(Long id) {
        return null;
    }

    @Override
    public Student updateById(Long id, StudentRequestDto student) {
        for (int i =0; i<studentDb.getStudentList().size(); i++){
            if (studentDb.getStudentList().get(i).getId().equals(id)){
                studentDb.getStudentList().get(i).setId(id);
                studentDb.getStudentList().get(i).setFullName(student.fullName());
                studentDb.getStudentList().get(i).setGender(Student.Gender.valueOf(student.gender().toUpperCase()));
                studentDb.getStudentList().get(i).setDateOfBirth(student.dateOfBirth());
                return studentDb.getStudentList().get(i);
            }
        }
        return null;
    }


    @Override
    public boolean removeById(Long id) {
        return studentDb.getStudentList()
                .removeIf(student -> student.getId().equals(id));
    }


}
