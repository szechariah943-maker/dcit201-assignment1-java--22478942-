// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 3 (Polymorphism)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("David Duval", "STF-001", 3500.0),
            new HourlyEmployee("Lucia Boateng", "STF-002", 25.0, 170.0),
            new CommissionEmployee("Jason Asare", "STF-003", 1500.0, 20000.0, 0.10),
            new Intern("Cal Hampton", "STF-004", 800.0)
        };

        Payroll payroll = new Payroll();
        payroll.printPayrollReport(staff);

        System.out.println("\n--- Role Breakdown ---");
        System.out.println("Hourly Total: GHS " + String.format("%.2f", payroll.calculateTotalPayroll(staff, "Hourly")));
        System.out.println("Commission Total: GHS " + String.format("%.2f", payroll.calculateTotalPayroll(staff, "Commission")));

        System.out.println("\n--- Type Check with instanceof ---");
        for (Employee emp : staff) {
            if (emp instanceof HourlyEmployee h) {
                System.out.println(h.getName() + " worked " + h.getHoursWorked() + " hrs at GHS " + String.format("%.2f", h.getHourlyRate()) + "/hr");
            }
        }
    }
}