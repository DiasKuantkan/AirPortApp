import java.util.List;

public class FlightService {
    static List<Flight> search(List<Flight> flights, String number) {
        return flights.stream().filter(f -> f.number.equals(number)).toList();
    }

    static List<Flight> delayed(List<Flight> flights) {
        return flights.stream().filter(f -> f.status == FlightStatus.DELAYED).toList();
    }

    static List<Flight> cancelledFlights(List<Flight> flights) {
        return flights.stream().filter(f -> f.status == FlightStatus.CANCELLED).toList();
    }
}
