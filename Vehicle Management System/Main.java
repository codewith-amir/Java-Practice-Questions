
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Car data input
        System.out.println("Enter Car details:");
        System.out.print("Brand: ");
        String carBrand = scanner.nextLine();
        System.out.print("Speed (km/h): ");
        int carSpeed = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("Fuel Type: ");
        String carFuelType = scanner.nextLine();
        System.out.print("Number of Doors: ");
        int numOfDoors = scanner.nextInt();
        scanner.nextLine(); // Consume newline before Bike input

        Car car = new Car(carBrand, carSpeed, carFuelType, numOfDoors);

        // Bike data input
        System.out.println("\nEnter Bike details:");
        System.out.print("Brand: ");
        String bikeBrand = scanner.nextLine();
        System.out.print("Speed (km/h): ");
        int bikeSpeed = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("Fuel Type: ");
        String bikeFuelType = scanner.nextLine();
        System.out.print("Has Sidecar (true/false): ");
        boolean hasSidecar = scanner.nextBoolean();

        Bike bike = new Bike(bikeBrand, bikeSpeed, bikeFuelType, hasSidecar);

        // Displaying information
        System.out.println("\nCar Information:");
        car.displayInfo();

        System.out.println("\nBike Information:");
        bike.displayInfo();

        scanner.close();
    }
}