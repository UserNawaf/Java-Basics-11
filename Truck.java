public class Truck implements Vehicle
{
    private String type;
    private int week;
    static final double rate =500;



    public Truck(String type,int week)
    {
        this.type=type;
        this.week=week;

    }

    @Override
    public double calculateRentalCost() {
        return rate * week;

    }

    @Override
    public void displayDetails() {
       //  System.out.println("Type: " + type + " Week: " + week + ",Rental Cost: " + calculateRentalCost());
   System.out.println("Type : "+type);
   System.out.println("Week : "+week);
   System.out.println("Rental cost : "+calculateRentalCost());
    }
}
