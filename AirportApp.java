import java.awt.BorderLayout;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AirportApp {
    static List<Flight> flights = new ArrayList<>();
    static DefaultTableModel model = new DefaultTableModel(
            new String[]{"Рейс", "Ұшу уақыты", "Терминал", "Мәртебе"}, 0);

    static void add(String number, int hours, String terminal, FlightStatus status) {
        Flight f = new Flight();
        f.number = number;
        f.departureTime = ZonedDateTime.now().plusHours(hours);
        f.terminal = terminal;
        f.status = status;
        flights.add(f);
    }

    static void show(List<Flight> list) {
        model.setRowCount(0);
        for (Flight f : list) {
            model.addRow(new Object[]{f.number,
                    f.departureTime.format(DateTimeFormatter.ofPattern("dd.MM HH:mm")),
                    f.terminal, f.status.message()});
        }
    }

    public static void main(String[] args) {
        add("KC851", 2, "T1", FlightStatus.SCHEDULED);
        add("KC612", 3, "T2", FlightStatus.DELAYED);
        add("DV705", 5, "T1", FlightStatus.CANCELLED);

        JFrame window = new JFrame("Әуежай: рейстер кестесі");
        JTextField number = new JTextField(10);
        JButton search = new JButton("Іздеу");
        JButton delayed = new JButton("Кешіккендер");
        JButton all = new JButton("Барлығы");

        search.addActionListener(e -> show(FlightService.search(flights, number.getText().trim())));
        delayed.addActionListener(e -> show(FlightService.delayed(flights)));
        all.addActionListener(e -> show(flights));

        JPanel top = new JPanel();
        top.add(new JLabel("Рейс:"));
        top.add(number);
        top.add(search);
        top.add(delayed);
        top.add(all);

        window.add(top, BorderLayout.NORTH);
        window.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        window.setSize(600, 300);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        show(flights);
        window.setVisible(true);
    }
}
