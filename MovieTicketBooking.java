public class MovieTicketBooking {
    public static void main(String[] args) {
        Customer c1 = new Customer("Rahul");
        Customer c2 = new Customer("Pooja", "Premium");
        Customer c3 = new Customer("Amit");

        System.out.println("Customer1: Name: " + c1.getName() + ", Ticket: " + c1.getTicketType());
        System.out.println("Customer2: Name: " + c2.getName() + ", Ticket: " + c2.getTicketType());
        System.out.println("Customer3: Name: " + c3.getName() + ", Ticket: " + c3.getTicketType());

        Customer.showTotalTickets();
    }
}

class Customer {
    private String name;
    private String ticketType;
    private static int totalTickets = 0;

    public Customer(String name) {
        this.name = name;
        this.ticketType = "Normal";
        totalTickets++;
    }

    public Customer(String name, String ticketType) {
        this.name = name;
        this.ticketType = ticketType;
        totalTickets++;
    }

    public String getName() {
        return name;
    }

    public String getTicketType() {
        return ticketType;
    }

    public static void showTotalTickets() {
        System.out.println("Total Tickets Sold: " + totalTickets);
    }
}

