package lab;
import java.util.Date;
import java.util.Calendar;
import java.time;
public class TestDate{
    public static void main(String[] args) {
    	LocalDate currentDate = LocalDate.now();
    	System.out.println("Current Date: " + currentDate);
    	LocalTime currentTime = LocalTime.now();
    	System.out.println("Current Time: " + currentTime);
    	LocalDateTime currentDateTime = LocalDateTime.now();
    	System.out.println("Current DateTime: " + currentDateTime);

    }
}
