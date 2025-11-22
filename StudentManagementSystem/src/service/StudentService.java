package service;

import dao.StudentDAO;
import model.Student;
import util.CSVUtil;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StudentService implements Exportable<Student> {
    private StudentDAO dao = new StudentDAO();
    private Scanner sc = new Scanner(System.in);

    private boolean isValidEmail(String email) {
        return Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$").matcher(email).matches();
    }

    public void addStudent() {
        System.out.print("Name: "); String name = sc.nextLine();
        String email;
        do {
            System.out.print("Email: "); email = sc.nextLine();
            if (!isValidEmail(email)) System.out.println("Invalid email!");
        } while (!isValidEmail(email));
        System.out.print("Course: "); String course = sc.nextLine();
        double fee;
        do { System.out.print("Fee: "); fee = sc.nextDouble(); sc.nextLine();
            if (fee <= 0) System.out.println("Fee must be > 0");
        } while (fee <= 0);

        dao.addStudent(new Student(name,email,course,fee));
        System.out.println("Student added.");
    }

    public void viewStudents(int pageSize) {
        List<Student> list = dao.getAllStudents();
        if (list.isEmpty()) { System.out.println("No students."); return; }
        int totalPages = (int) Math.ceil(list.size()*1.0/pageSize);
        for(int page=0; page<totalPages; page++){
            System.out.printf("\n--- Page %d ---\n", page+1);
            list.stream().skip(page*pageSize).limit(pageSize).forEach(Student::displayInfo);
            if(page!=totalPages-1) { System.out.print("Press Enter for next page..."); sc.nextLine(); }
        }
    }

    public void searchStudents() {
        List<Student> list = dao.getAllStudents();
        System.out.print("Search by name or course: "); String key = sc.nextLine().toLowerCase();
        list.stream()
            .filter(s -> s.getName().toLowerCase().contains(key) || s.getCourse().toLowerCase().contains(key))
            .forEach(Student::displayInfo);
    }

    public void sortStudents() {
        List<Student> list = dao.getAllStudents();
        System.out.println("1. Name  2. Fee"); int ch = sc.nextInt(); sc.nextLine();
        if(ch==1) list.sort(Comparator.comparing(Student::getName));
        else list.sort(Comparator.comparingDouble(Student::getFee));
        list.forEach(Student::displayInfo);
    }

    public void updateStudent() {
        System.out.print("Student ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("New Name: "); String name = sc.nextLine();
        System.out.print("New Email: "); String email = sc.nextLine();
        System.out.print("New Course: "); String course = sc.nextLine();
        System.out.print("New Fee: "); double fee = sc.nextDouble(); sc.nextLine();
        dao.updateStudent(new Student(id,name,email,course,fee));
        System.out.println("Updated.");
    }

    public void deleteStudent() {
        System.out.print("Student ID: "); int id = sc.nextInt(); sc.nextLine();
        dao.deleteStudent(id);
        System.out.println("Deleted.");
    }

    public void statistics() {
        List<Student> list = dao.getAllStudents();
        System.out.println("Total: " + list.size());
        System.out.println("Avg Fee: " + list.stream().mapToDouble(Student::getFee).average().orElse(0));
        Map<String, Long> perCourse = list.stream()
            .collect(Collectors.groupingBy(Student::getCourse,Collectors.counting()));
        System.out.println("Per Course: " + perCourse);
    }

    @Override
    public void exportToCSV(List<Student> list, String fileName) {
        CSVUtil.exportToCSV(list,fileName);
    }

    @Override
    public List<Student> importFromCSV(String fileName) {
        return CSVUtil.importFromCSV(fileName);
    }
}
