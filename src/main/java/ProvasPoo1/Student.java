package ProvasPoo1;

import java.time.LocalDate;
import java.time.Period;


public class Student {
    private final String id;
    private final String name;
    private final LocalDate admissionDate;

    private static final String DEFAULT_ID = "SC000000X";
    private static final String DEFAULT_NAME = "Default Student";
    private static final LocalDate DEFAULT_ADMISSION_DATE = LocalDate.now();

    public Student(String id, String name, LocalDate admissionDate) {
        if (isValidId(id) && name != null && !name.trim().isEmpty() && admissionDate != null) {
            this.id = id;
            this.name = name;
            this.admissionDate = admissionDate;
        } else {
            this.id = DEFAULT_ID;
            this.name = DEFAULT_NAME;
            this.admissionDate = DEFAULT_ADMISSION_DATE;
        }
    }

    private boolean isValidId(String id) {
        if (id == null) return false;
        if (id.length() != 9) return false;

        if (id.charAt(0) != 'S' || id.charAt(1) != 'C') return false;

        for (int i = 2; i < 8; i++) {
            char c = id.charAt(i);
            if (c < '0' || c > '9') return false;
        }

        char lastChar = id.charAt(8);
        return (lastChar >= '0' && lastChar <= '9') || lastChar == 'X';
    }

    public int getSemester() {
        if (admissionDate == null) return 0;

        LocalDate now = LocalDate.now();
        Period period = Period.between(admissionDate, now);

        int months = period.getYears() * 12 + period.getMonths();
        return (months / 6) + 1;
    }

    public String getStateAsString() {
        return String.format("%s | %s | Admission date = %s",
                id, name, admissionDate.toString());
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }
}