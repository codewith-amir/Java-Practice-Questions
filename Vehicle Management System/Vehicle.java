/*Q4 — Inheritance 🎯

	Tum ek Vehicle Management System bana rahe ho.

	Parent class Vehicle banao jisme hon: brand, speed, fuelType
	Constructor jo teeno initialize kare
	displayInfo() method
	Child class Car banao jo Vehicle se inherit kare — extra field: numOfDoors
	Child class Bike banao jo Vehicle se inherit kare — extra field: hasSidecar (boolean)
	Dono child classes mein super() use karke parent constructor call karo
	Dono ki apni displayInfo() ho jo pehle parent ki info phir apni extra info print kare

	main() mein Scanner se ek Car aur ek Bike ka data lo aur display karo.*/

public class Vehicle {
    protected String brand;
    protected int speed;
    protected String fuelType;

    public Vehicle(String brand, int speed, String fuelType) {
        this.brand = brand;
        this.speed = speed;
        this.fuelType = fuelType;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
    }
}


