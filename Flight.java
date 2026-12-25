public class Flight {
    String number;

    java.time.ZonedDateTime departureTime;

    String gate;

    // terminal

    FlightStatus status = FlightStatus.SCHEDULED;
}
