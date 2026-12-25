import java.time.ZonedDateTime;

public class Main {
    public static void main(String[] args) {
        Flight f = new Flight();
        f.departureTime = ZonedDateTime.now().plusHours(2);
        System.out.println(FlightStatus.DELAYED.message());
        System.out.println(FlightStatus.CANCELLED.message());
        System.out.println(Boarding.canBoard(f, ZonedDateTime.now(), true));
        System.out.println(Boarding.canBoard(f, ZonedDateTime.now(), false));
    }
}
