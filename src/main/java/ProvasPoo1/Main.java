package ProvasPoo1;

// Main.java
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("IFSP Course Enrollment System");
        System.out.println("----------------------------");

        Student student = new Student("SC203203", "Lucas Oliveira",
                LocalDate.of(2024, 9, 17));
        System.out.println("Created student: " + student.getStateAsString());
        System.out.println("Student's current semester: " + student.getSemester());
        System.out.println();

        Student invalidStudent = new Student("Invalid", "Invalid Student", null);
        System.out.println("Created invalid student: " + invalidStudent.getStateAsString());
        System.out.println();

        Course poo = new Course(
                LocalTime.of(19, 0),
                LocalTime.of(22, 30),
                "Object-orientation",
                "POO",
                "Lucas",
                DayOfWeek.TUESDAY,
                Room.C105
        );

        Course bd1 = new Course(
                LocalTime.of(8, 0),
                LocalTime.of(11, 30),
                "Databases I",
                "BD1",
                "Fabio",
                DayOfWeek.MONDAY,
                Room.C102
        );

        Course estruturaDados = new Course(
                LocalTime.of(19, 0),
                LocalTime.of(22, 30),
                "Data Structures",
                "ESD",
                "Jorge",
                DayOfWeek.WEDNESDAY,
                Room.C107
        );

        Course arquitetura = new Course(
                LocalTime.of(14, 0),
                LocalTime.of(17, 30),
                "Computer Architecture",
                "ARQ",
                "José",
                DayOfWeek.MONDAY,
                Room.C106
        );

        Course redesComputadores = new Course(
                LocalTime.of(19, 0),
                LocalTime.of(22, 30),
                "Computer Networks",
                "RED",
                "Maria",
                DayOfWeek.FRIDAY,
                Room.C104
        );

        Course invalidCourse = new Course(
                LocalTime.of(14, 0),
                LocalTime.of(12, 0),
                "",
                "INV",
                "Invalid",
                null,
                null
        );

        System.out.println("Created courses:");
        System.out.println(poo.getStateAsString());
        System.out.println(bd1.getStateAsString());
        System.out.println(estruturaDados.getStateAsString());
        System.out.println(arquitetura.getStateAsString());
        System.out.println(redesComputadores.getStateAsString());
        System.out.println("Invalid course: " + invalidCourse.getStateAsString());
        System.out.println();

        Enrollment enrollment = new Enrollment(student);
        System.out.println("Created enrollment for student: " + student.getName());
        System.out.println("Initial enrollment state: " + enrollment.getStateAsString());
        System.out.println();

        Enrollment invalidEnrollment = new Enrollment(invalidStudent);
        System.out.println("Created enrollment with invalid student:");
        System.out.println(invalidEnrollment.getStateAsString());
        System.out.println();

        System.out.println("Trying to enroll in courses:");

        boolean enrollResult1 = enrollment.enroll(poo);
        System.out.println("Enrolled in POO: " + enrollResult1);

        boolean enrollResult2 = enrollment.enroll(bd1);
        System.out.println("Enrolled in BD1: " + enrollResult2);

        System.out.println("Trying to enroll in course with time conflict (same time as POO):");
        boolean enrollResult3 = enrollment.enroll(redesComputadores);
        System.out.println("Enrolled in Computer Networks: " + enrollResult3);

        System.out.println("Trying to enroll in course with time conflict (same time as BD1):");
        boolean enrollResult4 = enrollment.enroll(estruturaDados);
        System.out.println("Enrolled in Data Structures: " + enrollResult4);

        boolean enrollResult5 = enrollment.enroll(arquitetura);
        System.out.println("Enrolled in Computer Architecture: " + enrollResult5);

        System.out.println("\nEnrollment state before concluding:");
        System.out.println(enrollment.getStateAsString());

        System.out.println("\nRemoving BD1 course:");
        enrollment.remove(bd1);

        System.out.println("Now trying to add Data Structures after removing BD1:");
        boolean enrollResult6 = enrollment.enroll(estruturaDados);
        System.out.println("Enrolled in Data Structures: " + enrollResult6);

        System.out.println("\nConcluding enrollment...");
        enrollment.conclude();
        System.out.println("Enrollment state after concluding:");
        System.out.println(enrollment.getStateAsString());

        System.out.println("\nTrying to modify enrollment after concluding:");
        boolean enrollResult7 = enrollment.enroll(bd1);
        System.out.println("Enrolled in BD1 after conclusion: " + enrollResult7);

        System.out.println("Trying to remove a course after conclusion:");
        enrollment.remove(poo);
        System.out.println("Final enrollment state:");
        System.out.println(enrollment.getStateAsString());
    }
}
