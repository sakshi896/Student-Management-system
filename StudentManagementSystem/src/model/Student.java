package model;

public class Student extends Person {
    private int id;
    private String course;
    private double fee;

    public Student() {}

    public Student(String name, String email, String course, double fee) {
        super(name, email);
        this.course = course;
        this.fee = fee;
    }

    public Student(int id, String name, String email, String course, double fee) {
        super(name, email);
        this.id = id;
        this.course = course;
        this.fee = fee;
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }

    @Override
    public void displayInfo() {
        System.out.printf("%-3d %-20s %-25s %-15s %.2f\n", id, getName(), getEmail(), course, fee);
    }
}
