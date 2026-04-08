
public class LuxuryBus extends Transport 
{

    public LuxuryBus(int id, String name, String from, String to, double dist) {
        super(id, name, from, to, dist);
    }
    public void calculateFare() {
        fare = (distance * 10) + 200;
        System.out.println("Fare Calculated Successfully (Luxury Bus)");
    }
}

