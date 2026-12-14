public class non_Subscribers extends Passengers {
    private boolean discountCoupon;

    public non_Subscribers(String name, String id, double tripCost, Cars reserved,boolean discountCoupon){
        super(name, id, tripCost, reserved);
       this.discountCoupon= discountCoupon;
    }


    @Override
    public void computeTripCost(Cars car) {
        if (car.getMaximumCapacity()==0){
            throw new IllegalArgumentException("car is full");
        } else {
            reserved = car;
            double price = car.getRoute().getPrice();
            if (discountCoupon) {
                tripCost = price - (price * 0.10);
            } else {

                tripCost = price;
            }
        }

}


    @Override
    public void display() {
        System.out.println("car name "+name+"car id "+id);
        if (reserved!=null) {
            System.out.println("car code " + reserved.getCode() +"\nprice "+reserved.getRoute().getPrice()+ "\nroute price " + tripCost);
        }else {
            System.out.println("car not reserved");
        }
    }
}
