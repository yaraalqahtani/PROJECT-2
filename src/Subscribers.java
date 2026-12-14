public class Subscribers extends Passengers{
    public Subscribers(String name, String id, double tripCost, Cars reserved) {
        super(name, id, tripCost, reserved);
    }

    @Override
    public void computeTripCost(Cars car) {
        if (car.maximumCapacity==0){
            throw new IllegalArgumentException("car is full");
        }else{
            reserved = car;
            double price=car.getRoute().getPrice();
            tripCost=price-(price*0.5);
        }
    }

    @Override
    public void display() {
        System.out.println("car name "+name+"\ncar id  "+id+"\ncar code " +reserved.getCode()+"\nroute price "+tripCost);
    }
}
