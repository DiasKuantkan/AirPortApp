public class Flight {
    String number;

    java.time.ZonedDateTime departureTime;

    String gate;

    String terminal;

    FlightStatus status = FlightStatus.SCHEDULED;
}
