public class Routes {

    protected String startPickUpAddress;
    protected String destinationAddress;
    protected double price;


public Routes(String startPickUpAddress,String destinationAddress,double price){
    this.destinationAddress=destinationAddress;
    this.startPickUpAddress=startPickUpAddress;
    this.price=price;
}

    public void setStartPickUpAddress(String startPickUpAddress) {
        this.startPickUpAddress = startPickUpAddress;
    }

    public void setDestinationAddress(String destinationAddress) {
        this.destinationAddress = destinationAddress;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getStartPickUpAddress() {
        return startPickUpAddress;
    }

    public String getDestinationAddress() {
        return destinationAddress;
    }

    public double getPrice() {
        return price;
    }
}
