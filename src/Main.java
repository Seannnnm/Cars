//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Sedan sedan = new Sedan("Toyota", "Silver", 2022, 4, "Automatic");

        System.out.println("=== Sedan Info ===");
        System.out.println(sedan);
        sedan.honk();
        sedan.openTrunk();

        System.out.println("\n--- Demonstrating METHOD OVERRIDING ---");

        sedan.accelerate();

        System.out.println("\n--- Demonstrating METHOD OVERLOADING ---");

        sedan.accelerate(120);

        sedan.accelerate(100, 4);

        sedan.stop();
        sedan.gas();

        System.out.println("\n=== Polymorphism Demo (Vehicle reference) ===");
        Vehicle v1 = new Sedan("Honda", "Blue", 2020, 4, "Manual");
        Vehicle v2 = new Motorcycle("Yamaha", "Black", 2021, false);
        Vehicle v3 = new Bus("Scania", "White", 2019, 60);

        Vehicle[] fleet = {v1, v2, v3};
        for (Vehicle v : fleet) {
            v.accelerate();
        }
    }
}