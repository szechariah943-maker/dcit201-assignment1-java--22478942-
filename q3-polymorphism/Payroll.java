// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 3 (Polymorphism)

public class Payroll {
    public double calculateTotalPayroll(Employee[] staff) {
        if (staff == null) {
            return 0.0;
        }

        double total = 0.0;
        for (Employee emp : staff) {
            if (emp != null) {
                total += emp.calculatePay();
            }
        }
        return total;
    }

    public double calculateTotalPayroll(Employee[] staff, String role) {
        if (staff == null || role == null) {
            return 0.0;
        }

        double total = 0.0;
        for (Employee emp : staff) {
            if (emp != null && role.equalsIgnoreCase(emp.getRole())) {
                total += emp.calculatePay();
            }
        }
        return total;
    }

    public void printPayrollReport(Employee[] staff) {
        if (staff == null) {
            System.out.println("No staff records available.");
            return;
        }

        for (Employee emp : staff) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
        System.out.println("Total Payroll: GHS " + String.format("%.2f", calculateTotalPayroll(staff)));
    }
}