public class SportsCar extends Vehicle implements Automobile {

    private int numberOfDoors;
    private String transmissionType;
    private int topSpeed;

    public SportsCar(String brand, String color, int year, int numberOfDoors,
                     String transmissionType, int topSpeed) {
        super(brand, color, year);
        this.numberOfDoors = numberOfDoors;
        this.transmissionType = transmissionType;
        this.topSpeed = topSpeed;
    }

    @Override
    public int getNumberOfDoors() { return numberOfDoors; }

    @Override
    public String getTransmissionType() { return transmissionType; }

    @Override
    public void honk() {
        System.out.println("SportsCar " + brand + " roars: VROOOOM!");
    }

    @Override
    public void openTrunk() {
        System.out.println("SportsCar " + brand + " pops the tiny trunk.");
    }

    @Override
    public void accelerate() {
        System.out.println("SportsCar " + brand + " LAUNCHES forward aggressively!");
    }

    @Override
    public void stop() {
        System.out.println("SportsCar " + brand + " screeches to a halt!");
    }

    @Override
    public void gas() {
        fuelLevel += 35;
        System.out.println("SportsCar refueled. Fuel level: " + fuelLevel + "%");
    }
}
