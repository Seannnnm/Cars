public abstract class Vehicle {
    protected String brand;
    protected String color;
    protected int year;
    protected double fuelLevel;

    public Vehicle(String brand, String color, int year) {
        this.brand = brand;
        this.color = color;
        this.year = year;
        this.fuelLevel = 100.0;
    }

    // Abstract methods
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    @Override
    public String toString() {
        return brand + " (" + color + ", " + year + ")";
    }
}