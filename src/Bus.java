public class Bus extends Vehicle {

    private int passengerCapacity;

    public Bus(String brand, String color, int year, int passengerCapacity) {
        super(brand, color, year);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public void accelerate() {
        System.out.println("Bus " + brand + " slowly accelerates with " + passengerCapacity + " passengers.");
    }

    @Override
    public void stop() {
        System.out.println("Bus " + brand + " opens doors and stops at the bus stop.");
    }

    @Override
    public void gas() {
        fuelLevel += 50;
        System.out.println("Bus refueled. Fuel level: " + fuelLevel + "%");
    }
}