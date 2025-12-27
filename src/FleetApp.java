import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {
    ArrayList<Vehicle> vehicles = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    boolean isRunning = true;

    public void run(){
        while (isRunning){
            int input;
            System.out.println("Fleet Management System\n" +
                    "1. Print all vehicles\n" +
                    "2. Add new car\n" +
                    "3. Add new bus\n" +
                    "4. Show total yearly insurance fees\n" +
                    "5. Show vehicles older than N years\n" +
                    "6. Perform service for all vehicles\n" +
                    "7. Quit");
            input = sc.nextInt();
            sc.nextLine();
            switch (input){
                case 1: printAllVehicles(); break;
                case 2: addNewCar(); break;
                case 3: addNewBus(); break;
                case 4: showTotalYearlyInsuranceFees(); break;
                case 5: showVehiclesOlderThanNYears(); break;
                case 6: performServiceForAllVehicles(); break;
                case 7: quit(); break;
            }
        }
    }

    public void printAllVehicles(){
        if (vehicles != null) {
            if (!vehicles.isEmpty()) {
                System.out.println(vehicles);
                return;
            }
        }
        System.out.println("No vehicles in the fleet");
    }
    public void addNewCar(){
        String model;
        int year;
        int basePrice;
        int numberOfDoors;
        System.out.println("Model of the car: ");
        model = sc.nextLine();
        System.out.println("Year of car: ");
        year = sc.nextInt();
        sc.nextLine();
        System.out.println("Base price of the car: ");
        basePrice = sc.nextInt();
        sc.nextLine();
        System.out.println("Number of doors of the car: ");
        numberOfDoors = sc.nextInt();
        sc.nextLine();
        Car newCar = new Car(model, year, basePrice, numberOfDoors);
        vehicles.add(newCar);
        System.out.println("Car added.");
    }
    public void addNewBus(){
        String model;
        int year;
        int basePrice;
        int passengerCapacity;
        System.out.println("Model of the bus: ");
        model = sc.nextLine();
        System.out.println("Year of bus: ");
        year = sc.nextInt();
        sc.nextLine();
        System.out.println("Base price of the bus: ");
        basePrice = sc.nextInt();
        sc.nextLine();
        System.out.println("Passenger capacity of the bus: ");
        passengerCapacity = sc.nextInt();
        sc.nextLine();
        Bus newBus = new Bus(model, year, basePrice, passengerCapacity);
        vehicles.add(newBus);
        System.out.println("Bus added.");
    }
    public void showTotalYearlyInsuranceFees(){
        double total = 0;
        for(Vehicle vehicle : vehicles){
            total = total + vehicle.calculateInsuranceFee();
        }
        System.out.println("total Yearly insurance fee: " + total);
    }
    public void showVehiclesOlderThanNYears(){
        int year;
        int N;
        System.out.println("Enter current year: ");
        year = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter older than how many years the car needs to be: ");
        N = sc.nextInt();
        sc.nextLine();
        for (Vehicle vehicle : vehicles){
            if (vehicle.getAge(year) > N){
                System.out.println(vehicle);
            }
        }
    }
    public void performServiceForAllVehicles(){
        for (Vehicle vehicle : vehicles){
            vehicle.performService();
        }
    }
    public void quit(){
        System.out.println("quitting...");
        isRunning = false;
    }
}
