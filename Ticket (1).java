public class Ticket {
    private static int ticketCounter = 0; // Static counter for ticket IDs
    private int ticketId;
    private String source;
    private String destination;
    private int distance;
    private int time;
    private double price; // New attribute for ticket price

    public Ticket(String source, String destination, int distance, int time, double price) {
        this.ticketId = ++ticketCounter; // Increment and assign ticket ID
        this.source = source;
        this.destination = destination;
        this.distance = distance;
        this.time = time;
        this.price = price; // Set the price
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getDistance() {
        return distance;
    }

    public int getTime() {
        return time;
    }

    public double getPrice() {
        return price; // Getter for price
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId + ", From: " + source + ", To: " + destination + 
               ", Distance: " + distance + " KM, Time: " + time + " minutes, Price: $" + price; // Include price in output
    }
}