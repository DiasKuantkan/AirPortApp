public class Flight {
    String number;

    java.time.ZonedDateTime departureTime = java.time.ZonedDateTime.parse("2026-12-30T10:00+05:00");

    String gate;

    String terminal;

    FlightStatus status = FlightStatus.SCHEDULED;
}
