package ProvasPoo1;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class Course {
    private final int id;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final String name;
    private final String code;
    private final String professor;
    private final DayOfWeek dayOfWeek;
    private final Room room;
    private static int nextId = 1;

    private static final LocalTime DEFAULT_START_TIME = LocalTime.of(8, 0);
    private static final LocalTime DEFAULT_END_TIME = LocalTime.of(10, 0);
    private static final String DEFAULT_NAME = "Default Course";
    private static final String DEFAULT_CODE = "DEF100";
    private static final String DEFAULT_PROFESSOR = "Default Professor";
    private static final DayOfWeek DEFAULT_DAY = DayOfWeek.MONDAY;
    private static final Room DEFAULT_ROOM = Room.C102;

    public Course(LocalTime startTime, LocalTime endTime, String name, String code,
                  String professor, DayOfWeek dayOfWeek, Room room) {

        boolean validParams = validateParams(startTime, endTime, name, code, professor, dayOfWeek, room);

        if (validParams) {
            this.startTime = startTime;
            this.endTime = endTime;
            this.name = name;
            this.code = code;
            this.professor = professor;
            this.dayOfWeek = dayOfWeek;
            this.room = room;
        } else {
            this.startTime = DEFAULT_START_TIME;
            this.endTime = DEFAULT_END_TIME;
            this.name = DEFAULT_NAME;
            this.code = DEFAULT_CODE;
            this.professor = DEFAULT_PROFESSOR;
            this.dayOfWeek = DEFAULT_DAY;
            this.room = DEFAULT_ROOM;
        }

        this.id = nextId++;
    }

    private boolean validateParams(LocalTime startTime, LocalTime endTime, String name,
                                   String code, String professor,
                                   DayOfWeek dayOfWeek, Room room) {
        if (startTime == null || endTime == null || name == null || code == null ||
                professor == null || dayOfWeek == null || room == null) {
            return false;
        }

        if (name.trim().isEmpty() || code.trim().isEmpty() || professor.trim().isEmpty()) {
            return false;
        }

        if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
            return false;
        }

        return true;
    }

    public int getWeeklyDurationInMinutes() {
        Duration duration = Duration.between(startTime, endTime);
        return (int) duration.toMinutes();
    }

    public String getStateAsString() {
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        return String.format("| id = %d | %s (%s) | %s | Start = %s | End = %s | %s | Room = %s |",
                id, name, code, dayOfWeek,
                startTime.format(timeFormatter),
                endTime.format(timeFormatter),
                professor, room);
    }

    public int getId() {
        return id;

    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String getProfessor() {
        return professor;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public Room getRoom() {
        return room;
    }
}