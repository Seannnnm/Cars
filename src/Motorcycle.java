public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, String color, int year, boolean hasSidecar) {
        super(brand, color, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void accelerate() {
        System.out.println("Motorcycle " + brand + " revs engine and accelerates!");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle " + brand + " applies brakes and stops.");
    }

    @Override
    public void gas() {
        fuelLevel += 20;
        System.out.println("Motorcycle refueled. Fuel level: " + fuelLevel + "%");
    }
}