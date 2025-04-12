package ProvasPoo1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Enrollment {
    private final int id;
    private final Student student;
    private Course[] courses;
    private LocalDateTime enrollmentTime;
    private boolean concluded;
    private static int nextId = 1;
    private static final int MAX_COURSES = 10;
    private int courseCount = 0;

    private static final int MAX_WEEKLY_MINUTES = 22 * 60;

    public Enrollment(Student student) {
        this.id = nextId++;
        this.enrollmentTime = LocalDateTime.now();
        this.courses = new Course[MAX_COURSES];

        if (student != null && !student.getId().equals("SC000000X")) {
            this.student = student;
            this.concluded = false;
        } else {
            this.student = new Student("SC000000X", "Default Student", LocalDateTime.now().toLocalDate());
            this.concluded = true;
        }
    }

    public boolean enroll(Course course) {
        if (concluded) {
            return false;
        }

        if (course == null) {
            return false;
        }

        if (courseCount >= MAX_COURSES) {
            return false;
        }

        if (hasTimeConflict(course)) {
            return false;
        }

        if (exceedsWeeklyHoursLimit(course)) {
            return false;
        }

        courses[courseCount++] = course;
        return true;
    }

    public void remove(Course course) {
        if (concluded) {
            return;
        }

        if (course == null) {
            return;
        }

        int courseIndex = -1;
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getId() == course.getId()) {
                courseIndex = i;
                break;
            }
        }

        if (courseIndex != -1) {
            for (int i = courseIndex; i < courseCount - 1; i++) {
                courses[i] = courses[i + 1];
            }
            courses[courseCount - 1] = null;
            courseCount--;
        }
    }

    public void conclude() {
        if (!concluded) {
            concluded = true;
            enrollmentTime = LocalDateTime.now();
        }
    }

    public String getStateAsString() {
        if (student.getId().equals("SC000000X")) {
            return "Invalid enrollment!";
        }

        if (!concluded) {
            return "Enrollment not concluded!";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("===========================================================================\n");
        sb.append(student.getStateAsString()).append("\n");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        sb.append("Enrollment Time: ").append(enrollmentTime.format(formatter)).append("\n");

        sb.append("--------------------------------------------------------------------------------------------------" +
                "-----------------------------\n");
        sb.append("Courses:\n");

        for (int i = 0; i < courseCount; i++) {
            sb.append(courses[i].getStateAsString()).append("\n");
        }

        sb.append("===========================================================================");
        return sb.toString();
    }

    private boolean hasTimeConflict(Course newCourse) {
        for (int i = 0; i < courseCount; i++) {
            Course existingCourse = courses[i];

            if (existingCourse.getDayOfWeek() == newCourse.getDayOfWeek()) {

                if (!(newCourse.getEndTime().isBefore(existingCourse.getStartTime()) ||
                        newCourse.getStartTime().isAfter(existingCourse.getEndTime()))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean exceedsWeeklyHoursLimit(Course newCourse) {
        int totalMinutes = 0;

        for (int i = 0; i < courseCount; i++) {
            totalMinutes += courses[i].getWeeklyDurationInMinutes();
        }

        totalMinutes += newCourse.getWeeklyDurationInMinutes();

        return totalMinutes > MAX_WEEKLY_MINUTES;
    }

    public int getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public LocalDateTime getEnrollmentTime() {
        return enrollmentTime;
    }

    public boolean isConcluded() {
        return concluded;
    }

    public Course[] getCourses() {
        Course[] courseCopy = new Course[courseCount];
        System.arraycopy(courses, 0, courseCopy, 0, courseCount);
        return courseCopy;
    }
}