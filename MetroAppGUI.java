import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;


public class MetroAppGUI {
    private Graph_M graph;
    private JFrame frame;
    private JTextArea outputArea;
    private JComboBox<String> sourceComboBox;
    private JComboBox<String> destinationComboBox;
    private JTextField ticketIdField;

    public MetroAppGUI() {
        graph = new Graph_M();
        Graph_M.Create_Metro_Map(graph);
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Metro Ticket Booking System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2));

        inputPanel.add(new JLabel("Source Station:"));
        sourceComboBox = new JComboBox<>(getStationNames());
        inputPanel.add(sourceComboBox);

        inputPanel.add(new JLabel("Destination Station:"));
        destinationComboBox = new JComboBox<>(getStationNames());
        inputPanel.add(destinationComboBox);

        inputPanel.add(new JLabel("Ticket ID (for cancellation):"));
        ticketIdField = new JTextField();
        inputPanel.add(ticketIdField);

        frame.add(inputPanel, BorderLayout.NORTH);

        JButton bookButton = new JButton("Book Ticket");
        bookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bookTicket();
            }
        });

        JButton cancelButton = new JButton("Cancel Ticket");
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cancelTicket();
            }
        });

        JButton displayButton = new JButton("Display Booked Tickets");
        displayButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayBookedTickets();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(bookButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(displayButton);

        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    private String[] getStationNames() {
        ArrayList<String> stationNames = new ArrayList<>(graph.vtces.keySet());
        return stationNames.toArray(new String[0]);
    }

    private void bookTicket() {
        String src = (String) sourceComboBox.getSelectedItem();
        String dst = (String) destinationComboBox.getSelectedItem();
        Ticket ticket = graph.bookTicket(src, dst);
        if (ticket != null) {
            outputArea.append("Ticket booked successfully: " + ticket + "\n");
        } else {
            outputArea.append("Booking failed: Invalid route.\n");
        }
    }

    private void cancelTicket() {
        try {
            int ticketId = Integer.parseInt(ticketIdField.getText());
            graph.cancelTicket(ticketId);
            outputArea.append("Ticket with ID " + ticketId + " has been canceled.\n");
        } catch (NumberFormatException e) {
            outputArea.append("Invalid Ticket ID.\n");
        }
    }

    private void displayBookedTickets() {
        outputArea.setText(""); // Clear previous output
        if (graph.getBookedTickets().isEmpty()) {
            outputArea.append("No tickets booked .\n");
        } else {
            outputArea.append("Booked Tickets:\n");
            for (Ticket ticket : graph.getBookedTickets().values()) {
                outputArea.append(ticket.toString() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MetroAppGUI();
            }
        });
    }
}