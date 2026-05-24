
    class Car extends Vehicle {
    private int numOfDoors;

    public Car(String brand, int speed, String fuelType, int numOfDoors) {
        super(brand, speed, fuelType);
        this.numOfDoors = numOfDoors;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + numOfDoors);
    }
}

