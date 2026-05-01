import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter= DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime =null ;
        while (alarmTime == null){
            try {
                System.out.print("Enter an alarm time [HH:MM:SS]: ");
                String inputTime = sc.nextLine();

                alarmTime = LocalTime.parse(inputTime, formatter);
                System.out.println("Alarm set for + " + alarmTime);
            }
            catch(DateTimeParseException e){
                System.out.println("Invalid alarm time format");
            }
        }
        AlarmClock clock =  new AlarmClock(alarmTime);
        Thread alarmThread = new Thread(clock);
        alarmThread.start();
        sc.close();
    }
}