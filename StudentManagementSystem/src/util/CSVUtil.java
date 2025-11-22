package util;

import model.Student;
import java.io.*;
import java.util.*;

public class CSVUtil {

    public static void exportToCSV(List<Student> students, String fileName) {
        try (PrintWriter pw = new PrintWriter(new File(fileName))) {
            pw.println("ID,Name,Email,Course,Fee");
            for (Student s : students) {
                pw.println(s.getId() + "," + s.getName() + "," + s.getEmail() + "," +
                        s.getCourse() + "," + s.getFee());
            }
            System.out.println("Data exported to " + fileName);
        } catch (FileNotFoundException e) { e.printStackTrace(); }
    }

    public static List<Student> importFromCSV(String fileName) {
        List<Student> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                list.add(new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3],
                        Double.parseDouble(data[4])
                ));
            }
            System.out.println("Data imported from " + fileName);
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }
}
