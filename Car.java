public class Car implements Vehicle {

    String model;
    private  int days;
    private static final double rate = 50.0;

    public Car(String model, int days)
    {
        this.model = model;
        this.days = days;
    }

    public double calculateRentalCost()
    {
        return rate * days;
    }



    public void displayDetails() {
        //   System.out.println("Car Model:" + model + " Days: " + days + ",Rental Cost: " + calculateRentalCost());

        System.out.println("Car Model : "+model);
        System.out.println("Days : "+days);
        System.out.println("Rental Cost : "+calculateRentalCost());
    }
}
