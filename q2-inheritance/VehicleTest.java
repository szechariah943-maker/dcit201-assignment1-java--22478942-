// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 2 (Inheritance)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.0, "Accra - Madina"),
            new Taxi("GW-4521-23", 5.0, true),
            new IntercityBus("GR-8820-25", 45, 10.0, "STC"),
            new VipBus("GT-9910-25", 32, 15.0, "OA Travel", true)
        };

        double distanceKm = 20.0;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for " + distanceKm + " km: GHS " + String.format("%.2f", v.calculateFare(distanceKm)));
            System.out.println("---");
        }

        try {
            Vehicle invalidVehicle = new Trotro("GR-0001-24", 0, 2.0, "Tema - Circle");
            System.out.println("Unexpectedly created: " + invalidVehicle.getDetails());
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid capacity: " + e.getMessage());
        }
    }
}