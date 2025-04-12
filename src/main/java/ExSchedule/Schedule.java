package ExSchedule;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Schedule {
    private LocalDate day;
    private LocalTime startTime;
    private LocalTime endTime;
    private Meeting[] meetings;
    private int meetingCount;
    private static final int MAX_MEETINGS = 24;

    public Schedule(LocalDate day, LocalTime startTime, LocalTime endTime) {
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.meetings = new Meeting[MAX_MEETINGS];
        this.meetingCount = 0;
    }

    public void addMeeting(Meeting meeting) throws IllegalArgumentException, IllegalStateException {
        if (meetingCount >= MAX_MEETINGS) {
            throw new IllegalStateException("Agenda cheia. Não é possível adicionar mais reuniões.");
        }

        if (meeting.getStartTime().isBefore(this.startTime) ||
                meeting.getEndTime().isAfter(this.endTime)) {
            throw new IllegalArgumentException("A reunião deve estar dentro do horário de trabalho: " +
                    this.startTime + " - " + this.endTime);
        }


        for (int i = 0; i < meetingCount; i++) {
            Meeting existingMeeting = meetings[i];
            if (!(meeting.getEndTime().isBefore(existingMeeting.getStartTime()) ||
                    meeting.getStartTime().isAfter(existingMeeting.getEndTime()))) {
                throw new IllegalArgumentException("A reunião se sobrepõe com uma reunião existente: " +
                        existingMeeting.getDescription());
            }
        }

        meetings[meetingCount] = meeting;
        meetingCount++;
    }

    public void removeMeeting(Meeting meeting) {
        for (int i = 0; i < meetingCount; i++) {
            if (meetings[i].equals(meeting)) {
                for (int j = i; j < meetingCount - 1; j++) {
                    meetings[j] = meetings[j + 1];
                }
                meetings[meetingCount - 1] = null;
                meetingCount--;
                return;
            }
        }
    }

    public double percentageSpentInMeetings() {
        long workDayMinutes = Duration.between(startTime, endTime).toMinutes();
        if (workDayMinutes == 0) return 0.0;

        long totalMeetingMinutes = 0;
        for (int i = 0; i < meetingCount; i++) {
            totalMeetingMinutes += meetings[i].getDurationInMinutes();
        }

        return ((double) totalMeetingMinutes / workDayMinutes) * 100.0;
    }

    public String scheduleAsString() {
        StringBuilder sb = new StringBuilder();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        sb.append("Agenda para ").append(day.format(dateFormatter)).append("\n");
        sb.append("Horário de trabalho: ")
                .append(startTime.format(timeFormatter)).append(" - ")
                .append(endTime.format(timeFormatter)).append("\n");

        if (meetingCount == 0) {
            sb.append("Nenhuma reunião agendada.");
        } else {
            sb.append("Reuniões agendadas:\n");
            for (int i = 0; i < meetingCount; i++) {
                sb.append((i + 1)).append(". ").append(meetings[i].toString()).append("\n");
            }
            sb.append("\nPorcentagem do dia em reuniões: ")
                    .append(String.format("%.2f", percentageSpentInMeetings()))
                    .append("%");
        }

        return sb.toString();
    }

    public Meeting[] getMeetings() {
        Meeting[] meetingsCopy = new Meeting[meetingCount];

        for (int i = 0; i < meetingCount; i++) {
            meetingsCopy[i] = meetings[i];
        }

        return meetingsCopy;
    }

    public LocalDate getDay() {
        return day;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }
}
