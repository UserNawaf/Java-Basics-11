public class Bike implements Vehicle{
    String brand;
    int hour;
    private  static final double rate =10;


     public Bike(String brand,int hour)
     {
         this.brand=brand;
         this.hour=hour;
     }


    @Override
    public double calculateRentalCost()
    {
         return rate * hour;
    }

    @Override
    public void displayDetails()
    {

        System.out.println("Brand :"+brand);
        System.out.println("Hour"+hour);
        System.out.println("Rental Cost"+calculateRentalCost());

    }

}
