public class PartTimeEmployee extends GenericEmployee {
    private double hourlyRate;
    private double hoursWorked;

    public PartTimeEmployee() {
        super();
    }

    public PartTimeEmployee(String name, String position, String email, String phoneNumber, double hourlyRate, double hoursWorked) {
        super(name, position, email, phoneNumber);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double calculateTakeHomePay() {
        return hourlyRate * hoursWorked * 0.8;
    }

    public void printPaySlip() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Salary: " + calculateTakeHomePay());
    }
}
