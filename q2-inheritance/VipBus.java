// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 2 (Inheritance)

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean isHasWifi() {
        return hasWifi;
    }

    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    public String getDetails() {
        String wifiStatus = hasWifi ? "Wi-Fi: Yes" : "Wi-Fi: No";
        return super.getDetails() + " | " + wifiStatus;
    }
}