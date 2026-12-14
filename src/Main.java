//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
ArrayList<Passengers >passengersArrayList=new ArrayList<>();
    ArrayList<Cars >carsArrayList=new ArrayList<>();


    Routes routes1= new Routes("TT","RR",60);
    Routes routes2=new Routes("yy","ii",45);
//    Routes routes3=new Routes("pp","bb",85);


//    System.out.println("car 1 ");
    Cars car1=new Cars("887",8,routes1);
    carsArrayList.add(car1);
//    System.out.println("car 2 ");
    Cars car2=new Cars("990",0,routes2);
    carsArrayList.add(car2);
//    System.out.println("car 3 ");
//    Cars car3=new Cars("098",9,routes3);

    //Passenger1
    Passengers p1=new Subscribers("mazda","01",80,car1);
    //Passenger2
    Passengers p2=new non_Subscribers("camry","11",99,car2,true);
    //Passenger3
//    Passengers p3=new non_Subscribers("ford","12",90,car3,false);

    //add Passenger1 to list
    passengersArrayList.add(p1);
    //add Passenger2 to list
    passengersArrayList.add(p2);
    //add Passenger3 to list
//    passengersArrayList.add(p3);


    try {
        for (int i=0;i<passengersArrayList.size();i++) {

            passengersArrayList.get(i).computeTripCost(carsArrayList.get(i));
        }
}catch (IllegalArgumentException e) {
        System.out.println("error");
    }

    for (Passengers p :passengersArrayList){
      p.display();
    }


}
