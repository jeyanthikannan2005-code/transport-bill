
public class CityBus extends Transport {
    public CityBus(int id, String name, String from, String to, double dist) {
        super(id, name, from, to, dist);
    }
    @Override
    public void calculateFare() 
    {
        fare = distance * 5;
        System.out.println("Fare Calculated Successfully (City Bus)");
    }
}
