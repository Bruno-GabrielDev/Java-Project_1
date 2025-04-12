package ExSchedule;

import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class Meeting {
    private String description;
    private LocalTime startTime;
    private LocalTime endTime;
    private long durationInMinutes;

    public Meeting(String description, LocalTime startTime, LocalTime endTime) {
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.durationInMinutes = Duration.between(startTime, endTime).toMinutes();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
        this.durationInMinutes = Duration.between(startTime, this.endTime).toMinutes();
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
        this.durationInMinutes = Duration.between(this.startTime, endTime).toMinutes();
    }

    public long getDurationInMinutes() {
        return durationInMinutes;
    }

    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return description + " (" + startTime.format(formatter) + " - " +
                endTime.format(formatter) + ", " + durationInMinutes + " minutos)";
    }
}
