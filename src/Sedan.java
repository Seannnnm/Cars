public class Sedan extends Vehicle implements Automobile {

    private int numberOfDoors;
    private String transmissionType;

    public Sedan(String brand, String color, int year, int numberOfDoors, String transmissionType) {
        super(brand, color, year);
        this.numberOfDoors = numberOfDoors;
        this.transmissionType = transmissionType;
    }

    // --- Automobile interface methods ---
    @Override
    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public String getTransmissionType() {
        return transmissionType;
    }

    @Override
    public void honk() {
        System.out.println("Sedan " + brand + " goes: Beep beep!");
    }

    @Override
    public void openTrunk() {
        System.out.println("Sedan " + brand + "'s trunk is now open.");
    }

    // --- Vehicle abstract methods (overriding) ---
    @Override
    public void accelerate() {
        System.out.println("Sedan " + brand + " accelerates smoothly.");
    }

    // Method OVERLOADING – accelerate with a target speed
    public void accelerate(int targetSpeed) {
        System.out.println("Sedan " + brand + " accelerates to " + targetSpeed + " km/h.");
    }

    // Method OVERLOADING – accelerate with speed and gear
    public void accelerate(int targetSpeed, int gear) {
        System.out.println("Sedan " + brand + " accelerates to " + targetSpeed +
                " km/h in gear " + gear + ".");
    }

    @Override
    public void stop() {
        System.out.println("Sedan " + brand + " brakes and comes to a full stop.");
    }

    @Override
    public void gas() {
        fuelLevel += 40;
        System.out.println("Sedan refueled. Fuel level: " + fuelLevel + "%");
    }
}