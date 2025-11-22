package main;

import service.StudentService;
import java.util.Scanner;
import model.Student;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while(true){
            System.out.println("\n--- Ultimate OOP Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students (Pagination)");
            System.out.println("3. Search Students");
            System.out.println("4. Sort Students");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Statistics");
            System.out.println("8. Export CSV");
            System.out.println("9. Import CSV");
            System.out.println("10. Exit");
            System.out.print("Choice: "); int choice = sc.nextInt(); sc.nextLine();

            switch(choice) {
            case 1:
                service.addStudent();
                break;
            case 2:
                service.viewStudents(5);
                break;
            case 3:
                service.searchStudents();
                break;
            case 4:
                service.sortStudents();
                break;
            case 5:
                service.updateStudent();
                break;
            case 6:
                service.deleteStudent();
                break;
            case 7:
                service.statistics();
                break;
            case 8:
                List<Student> allStudents = service.importFromCSV("students.csv");
                service.exportToCSV(allStudents, "students.csv");
                break;
            case 9:
                List<Student> imported = service.importFromCSV("students.csv");
                imported.forEach(s -> service.addStudent());
                break;
            case 10:
                System.out.println("Exiting...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice!");
        }

            }
        }
    }

