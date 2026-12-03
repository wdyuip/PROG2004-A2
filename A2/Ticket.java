/**
 * Ticket class represents park admission ticket
 */
public class Ticket {
    private String ticketId;
    private String visitorId;
    private double price;

    public Ticket(String ticketId, String visitorId, double price) {
        this.ticketId = ticketId;
        this.visitorId = visitorId;
        this.price = price;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getVisitorId() {
        return visitorId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId='" + ticketId + '\'' +
                ", visitorId='" + visitorId + '\'' +
                ", price=" + price +
                '}';
    }
}