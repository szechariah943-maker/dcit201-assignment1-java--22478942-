// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 3 (Polymorphism)

public class Intern extends Employee {
    private double stipend;

    public Intern(String name, String staffId, double stipend) {
        super(name, staffId, stipend);
        this.stipend = stipend;
    }

    public double getStipend() {
        return stipend;
    }

    public double calculatePay() {
        return stipend;
    }

    public String getRole() {
        return "Intern";
    }
}