import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AlarmClock implements Runnable{
    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner sc;
    AlarmClock(LocalTime alarmTime, String filePath,  Scanner sc){
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.sc = sc;
    }
    @Override
    public void run() {
        while(LocalTime.now().isBefore(alarmTime)){
            try{
                Thread.sleep(1000);
                LocalTime now = LocalTime.now();

                System.out.printf("\r%02d:%02d:%02d",
                        now.getHour(),
                        now.getMinute(),
                        now.getSecond());
            }
            catch(InterruptedException e){
                System.out.println("Thread interrupted");
            }

        }
        System.out.println("\n Alarm Clock has been stopped");
        sound(filePath);
    }

    private void sound(String filePath) {
        File audio = new File(filePath);
        try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(audio)) {
           Clip clip = AudioSystem.getClip();
           clip.open(audioStream);
           clip.start();
           System.out.println("Press ENTER to stop: ");
           sc.nextLine();
           clip.stop();
           sc.close();
        }
        catch(InputMismatchException e){
            System.out.println("Input Mismatch");
        }
        catch(javax.sound.sampled.UnsupportedAudioFileException e){
            System.out.println("Audio File Not Found");
        }
        catch (java.io.IOException e){
            System.out.println("IO Error");
        }
        catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }


    }
}
