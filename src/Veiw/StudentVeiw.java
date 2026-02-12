package Veiw;


import Model.dto.StudentRequestDto;
import Model.dto.StudentResponseDto;
import Model.entities.Student;
import excaption.StudentException;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class StudentVeiw {
    private final static Scanner scanner = new Scanner(System.in);

    public StudentRequestDto displayStudentCreateDto() {

        String fullName = inputFullName();

        Student.Gender gender = inputGender();

        System.out.print("[+] Enter Date of Birth(Format yyyy-MM-dd): ");
        String dob = scanner.nextLine();
        String[] parts = dob.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);
        LocalDate dateOfBirth = LocalDate.of(year, month, day);

        return new StudentRequestDto(
                fullName,
                gender.name(),
                dateOfBirth
        );
    }

    public Student.Gender inputGender() {
        while (true) {
            System.out.print("[+] Enter Gender (MALE/FEMALE): ");
            String input = scanner.nextLine().trim().toUpperCase();

            try {
                return Student.Gender.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Please type MALE or FEMALE.");
            }
        }
    }

    public String inputFullName() {
        while (true) {
            System.out.print("[+] Enter Full Name: ");
            String fullName = scanner.nextLine().trim();

            if (fullName.isEmpty()) {
                System.out.println("Name cannot be empty.");
                continue;
            }

            boolean isValid = true;
            for (char c : fullName.toCharArray()) {
                if (!Character.isLetter(c) && c != ' ') {
                    isValid = false;
                    break;
                }
            }

            if (!isValid) {
                System.out.println("Name must contain letters and spaces only.");
            } else {
                return fullName;
            }
        }
    }



    public void displaySingleStudent(StudentResponseDto responseDto){
        Table table = new Table(
                4,BorderStyle.UNICODE_BOX
        );
        table.addCell("Student Information",
                new CellStyle(CellStyle.HorizontalAlign.center) ,4);
        table.addCell("ID");
        table.addCell(responseDto.id().toString(),3);
        table.addCell("Full Name");
        table.addCell(responseDto.fullName(),3);
        table.addCell("Gender");
        table.addCell(responseDto.gender(),3);
        table.addCell("Data Of Birth");
        table.addCell(responseDto.dateofbirth().toString(),3);

        System.out.println(table.render());
    }

    public void displayStudentList(List<StudentResponseDto> students){
        Table table = new Table(
                4, BorderStyle.CLASSIC
        );
        String[] columns = {"ID","fullName","Gender","Data Of Birth"};
        for (String column : columns){
            table.addCell(column);
        }
        students.forEach(student -> {
            table.addCell(student.id().toString());
            table.addCell(student.fullName());
            table.addCell(student.gender());
            table.addCell(student.dateofbirth().toString());
        });
        System.out.println(table.render());
    }

    public Long showIdInput(){
        System.out.print("Enter ID: ");
        return Long.parseLong(scanner.nextLine());
    }


    public int showMenuAndGetOption(){
        System.out.println("""
                1.create
                2.Show All Students
                3.remove
                4.Update
                0.Exit
                """);
        System.out.print("Choose an option");
        return  Integer.parseInt(scanner.nextLine());
    }
}


