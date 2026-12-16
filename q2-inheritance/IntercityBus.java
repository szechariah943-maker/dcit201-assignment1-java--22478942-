// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 2 (Inheritance)

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}