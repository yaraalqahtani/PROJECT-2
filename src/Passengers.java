public abstract class  Passengers {
    protected String name;
    protected String id;
    protected double tripCost;
   protected Cars reserved;

    public Passengers(String name, String id, double tripCost, Cars reserved) {
        this.name = name;
        this.id = id;
        this.tripCost = tripCost;
        this.reserved = reserved;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTripCost(double tripCost) {
        this.tripCost = tripCost;
    }

    public void setReserved(Cars reserved) {
        this.reserved = reserved;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public double getTripCost() {
        return tripCost;
    }

    public Cars getReserved() {
        return reserved;
    }

    public abstract void computeTripCost(Cars car);
public abstract void display();


}
