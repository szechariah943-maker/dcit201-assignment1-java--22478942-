// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 2 (Inheritance)

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "A/C: Yes" : "A/C: No";
        return super.getDetails() + " | " + acStatus;
    }
}