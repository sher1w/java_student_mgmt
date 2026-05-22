public class Student {
    private int id;
    private String name;
    private double cgpa;

    // Constructor
    public Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getCgpa() { return cgpa; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    // Display student info
    public void display() {
        System.out.println("+----+----------------------+------+");
        System.out.printf("| %-2d | %-20s | %-4.2f |\n", id, name, cgpa);
        System.out.println("+----+----------------------+------+");
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | CGPA: " + cgpa;
    }
}
