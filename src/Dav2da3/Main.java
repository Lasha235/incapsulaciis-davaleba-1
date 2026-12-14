package Dav2da3;


public class Main {

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student("Giorgi", "Gelashvili", 19, 1, 85.5);
        students[1] = new Student("Nika", "Kiladze", 20, 2, 92.0);
        students[2] = new Student("Luka", "Guruli", 18, 1, 78.5);
        students[3] = new Student("Ana", "Abramishvili", 21, 3, 95.0);
        students[4] = new Student("Mari", "Abuseridze", 19, 2, 88.0);

        String result = bestStudent(students);

        System.out.println("საუკეთესო სტუდენტია: " + result);
    }

    public static String bestStudent(Student[] students) {

        Student best = students[0];

        for (int i = 1; i < students.length; i++) {

            if (students[i].getAverageGrade() >
                    best.getAverageGrade()) {

                best = students[i];
            }
        }

        return best.getFirstName() + " " + best.getLastName();
    }
}
