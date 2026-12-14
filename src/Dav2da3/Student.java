package Dav2da3;

public class Student {

    private String firstName;
    private String lastName;
    private int age;
    private int course;
    private double averageGrade;

    public Student(String firstName, String lastName,
                   int age, int course, double averageGrade) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.course = course;
        this.averageGrade = averageGrade;
    }

    // Get metodebi

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public int getCourse() {
        return course;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    // Set metodebi

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public void setAverageGrade(double averageGrade) {
        this.averageGrade = averageGrade;
    }
}