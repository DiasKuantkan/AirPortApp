import java.time.ZonedDateTime;

public class Boarding {
    static boolean canBoard(Flight f, ZonedDateTime checkIn, boolean securityPassed) {
        return checkIn.isBefore(f.departureTime.minusMinutes(40)) && securityPassed;
    }
}
