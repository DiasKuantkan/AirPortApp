public enum FlightStatus {
    SCHEDULED, DELAYED, CANCELLED;

    String message() {
        if (this == DELAYED) return "Рейс кешіктірілді";
        if (this == CANCELLED) return "Рейс тоқтатылды";
        return "Рейс кесте бойынша";
    }
}
