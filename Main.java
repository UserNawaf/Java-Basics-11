import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        List<Vehicle> rentedVehicle = new ArrayList<>();

        try {

            while (true) {
                System.out.println("Welcome to Vehicle System");
                System.out.println("1 - Rent Car : ");
                System.out.println("2 - Rent Bile");


                System.out.println("3 - Rented Truck");

                System.out.println("4 - View Rented Vehicle ");
                System.out.println("5 - Exit");

                System.out.println("Enter your choice");
                int choice = scan.nextInt();


                switch (choice) {
                    case 1:
                        scan.nextLine();

                        System.out.println("Enter car model");
                        String carModel = scan.nextLine();

                        System.out.println("Enter Rental Days");
                        int days = scan.nextInt();

                        Car car = new Car(carModel, days);


                        rentedVehicle.add(car);
                        car.displayDetails();
                        break;


                    case 2:
                         scan.nextLine();

                        System.out.println("Enter brand");
                        String brandBike = scan.nextLine();

                        System.out.println("Enter hour");
                        int hourBike = scan.nextInt();
                        Bike bike = new Bike(brandBike, hourBike);

                        rentedVehicle.add(bike);

                        bike.displayDetails();
                        break;


                    case 3:
                        scan.nextLine();
                        System.out.println("Enter type");
                        String type = scan.nextLine();

                        System.out.println("Enter week");
                        int week = scan.nextInt();


                        Truck truck = new Truck(type, week);

                        rentedVehicle.add(truck);
                        truck.displayDetails();
                        break;


                    case 4:
                        System.out.println(" View Rented Vehicle");

                        for (Vehicle vehicle : rentedVehicle) {
                            vehicle.displayDetails();

                        }
                        break;


                    case 5:

                        System.out.println("Thank you");
                        scan.close();
                        return;


                    default:
                        System.out.println("Invalid choice");

                }


            }
        }


        catch (InputMismatchException e)
        {

            System.out.println("Please Enter only numbers");

        }

        {

        }
    }
}
