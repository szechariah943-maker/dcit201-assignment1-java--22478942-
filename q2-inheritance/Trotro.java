// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 2 (Inheritance)

public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        if (route == null || route.trim().isEmpty()) {
            throw new IllegalArgumentException("Route is required.");
        }
        this.route = route.trim();
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}