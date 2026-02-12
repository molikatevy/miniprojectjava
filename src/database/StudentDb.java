package database;


import Model.entities.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDb {
    private final List<Student> studentList;

    public StudentDb(){
        studentList = new ArrayList<>() {{
            add(new Student("Yucky", Student.Gender.MALE, LocalDate.of(2003, 3, 15)));
            add(new Student("Lyly", Student.Gender.FEMALE, LocalDate.of(2005, 5, 12)));
            add(new Student("MoMo", Student.Gender.FEMALE, LocalDate.of(2006, 12, 12)));
            add(new Student("Dara", Student.Gender.MALE, LocalDate.of(2002, 8, 21)));
            add(new Student("Sokha", Student.Gender.MALE, LocalDate.of(2001, 11, 5)));
            add(new Student("Sreyneang", Student.Gender.FEMALE, LocalDate.of(2004, 2, 9)));
            add(new Student("Chantha", Student.Gender.MALE, LocalDate.of(2003, 6, 30)));
            add(new Student("Pisey", Student.Gender.FEMALE, LocalDate.of(2005, 9, 18)));
            add(new Student("Vannak", Student.Gender.MALE, LocalDate.of(2000, 1, 25)));
            add(new Student("Rathana", Student.Gender.FEMALE, LocalDate.of(2006, 7, 7)));
        }};
    }

    public  List<Student> getStudentList(){
        return studentList;
    }
}
