package Controller;

import Model.DAO.StudentDao;
import Model.dto.StudentRequestDto;
import Model.dto.StudentResponseDto;
import Model.entities.Student;
import Model.service.StudentService;
import Veiw.StudentVeiw;
import database.StudentDb;
import excaption.StudentException;

import java.util.List;
import java.util.Scanner;

public class StudentController {
    private final StudentDao dao;
    private final StudentVeiw view;
    private final StudentService service;
    public static StudentDb db = new StudentDb();

    static int size = db.getStudentList().size();
    static int pageNumber = 1;
    static int pageSize =5;
    static int totalPage = (size + pageSize - 1)/pageSize;
    static int offset = (pageNumber - 1) * pageSize;

    public StudentController(StudentDao dao, StudentVeiw view, StudentService service, StudentDb studentDb) {
        this.dao = dao;
        this.view =view;
        this.service= service;
        this.db = studentDb;
    }

    public void create(){
        try {
            StudentRequestDto request = view.displayStudentCreateDto();

            StudentResponseDto  response = service.createStudent(request);

            view.displaySingleStudent(response);
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void showAll() {

        Scanner scanner = new Scanner(System.in);
        int total = service.getTotalStudents();

        if (total == 0) {
            System.out.println("No students found.");
            return;
        }

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Show ALL data");
            System.out.println("2. Show with Paging");
            System.out.println("3. Next page");
            System.out.println("4. Previous page");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int option = scanner.nextInt();

            switch (option) {

                case 1 -> {
                    List<StudentResponseDto> students =
                            service.getAllStudents(0, total);

                    view.displayStudentList(students);
                }

                case 2 -> {
                    System.out.print("Enter page size: ");
                    pageSize = scanner.nextInt();

                    if (pageSize <= 0) {
                        System.out.println("Invalid page size!");
                        continue;
                    }

                    pageNumber = 1;
                    totalPage = (total + pageSize - 1) / pageSize;
                    offset = 0;

                    List<StudentResponseDto> students =
                            service.getAllStudents(offset, pageSize);

                    view.displayStudentList(students);
                    System.out.println("Page " + pageNumber + " / " + totalPage);
                }

                case 3 -> {
                    if (pageSize == 0) {
                        System.out.println("Please set page size first!");
                        continue;
                    }

                    if (pageNumber >= totalPage) {
                        System.out.println("Already last page!");
                        continue;
                    }

                    pageNumber++;
                    offset = (pageNumber - 1) * pageSize;

                    List<StudentResponseDto> students =
                            service.getAllStudents(offset, pageSize);

                    view.displayStudentList(students);
                    System.out.println("Page " + pageNumber + " / " + totalPage);
                }

                case 4 -> {
                    if (pageNumber <= 1) {
                        System.out.println("Already first page!");
                        continue;
                    }

                    pageNumber--;
                    offset = (pageNumber - 1) * pageSize;

                    List<StudentResponseDto> students =
                            service.getAllStudents(offset, pageSize);

                    view.displayStudentList(students);
                    System.out.println("Page " + pageNumber + " / " + totalPage);
                }

                case 0 -> {
                    System.out.println("Exit.");
                    return;
                }

                default -> System.out.println("<<==Invalid option==>>");
            }
        }
    }


    public void update(){
        try {
            Long id = view.showIdInput();
            StudentRequestDto stuToupdate = view.displayStudentCreateDto();
            Student stu = dao.updateById(id, stuToupdate);
        } catch (StudentException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(){
        Long id  = view.showIdInput();
        if (service.deleteByID(id)){
            System.out.println("Remove successfully");
        }else {
            System.out.println("Failed to remove");
        }
    }

    public void run(){
        while (true) {
            int option = view.showMenuAndGetOption();

            switch (option){
                case 1 -> create();
                case 2 -> showAll();
                case 3 -> delete();
                case 4 ->update();
                case 0 -> {
                    System.out.println("Exit.......");
                    System.exit(0);
                }
            }
        }
    }
}
