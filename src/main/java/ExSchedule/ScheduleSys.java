package ExSchedule;

import java.time.LocalDate;
import java.time.LocalTime;

public class ScheduleSys {
    public static void main(String[] args) {
        try {
            LocalDate today = LocalDate.now();
            Schedule schedule = new Schedule(today, LocalTime.of(8, 0), LocalTime.of(17, 0));


            Meeting meeting1 = new Meeting("Reunião de planejamento",
                    LocalTime.of(9, 0),
                    LocalTime.of(10, 30));
            schedule.addMeeting(meeting1);

            Meeting meeting2 = new Meeting("Revisão de projeto",
                    LocalTime.of(11, 0),
                    LocalTime.of(12, 0));
            schedule.addMeeting(meeting2);

            Meeting meeting3 = new Meeting("Almoço com cliente",
                    LocalTime.of(12, 30),
                    LocalTime.of(14, 0));
            schedule.addMeeting(meeting3);

            System.out.println(schedule.scheduleAsString());

            try {
                Meeting invalidMeeting = new Meeting("Reunião inválida",
                        LocalTime.of(10, 0),
                        LocalTime.of(11, 30));
                schedule.addMeeting(invalidMeeting);
            } catch (IllegalArgumentException e) {
                System.out.println("\nErro: " + e.getMessage());
            }

            try {
                Meeting invalidMeeting = new Meeting("Reunião fora do horário",
                        LocalTime.of(17, 30),
                        LocalTime.of(18, 30));
                schedule.addMeeting(invalidMeeting);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }

            schedule.removeMeeting(meeting2);
            System.out.println("\nAgenda após remover a reunião de revisão:");
            System.out.println(schedule.scheduleAsString());

        } catch (Exception e) {
            System.err.println("Ocorreu um erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
