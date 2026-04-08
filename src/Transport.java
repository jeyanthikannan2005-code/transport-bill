
abstract class Transport 
{
    private int passengerId;
    private String passengerName;
    protected String fromCity;
    protected String toCity;
    protected double distance;
    protected double fare;
    public Transport(int id, String name, String from, String to, double dist) {
        this.passengerId = id;
        this.passengerName = name;
        this.fromCity = from;
        this.toCity = to;
        this.distance = dist;
    }
    public abstract void calculateFare();
    public void displayTicket() 
    {
        System.out.println("\n----- TICKET DETAILS -----");
        System.out.println("Passenger ID   : " + passengerId);
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Route          : " + fromCity + " -> " + toCity);
        System.out.println("Distance       : " + distance + " km");
        System.out.println("Total Fare     : " + fare);
    }
}
