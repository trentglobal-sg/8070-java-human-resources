
// Employee now inherits from GenericEmployee
// so everything in GenericEmployee is also available in Employee
public class Employee extends GenericEmployee {

    // private members
    private double salary; // annual
    private double leave;

    // default constructor
    public Employee() {
        // The `super` refers to the parent class
        super();
        salary = 0;
        leave = 14;
    }

    public Employee(String name, String position, String email, String phoneNumber, double salary, double leave) {
        super(name, position, email, phoneNumber);
        this.salary = salary;
        this.leave = leave;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getLeave() {
        return leave;
    }

    public void setLeave(double leave) {
        this.leave = leave;
    }

    public double calculateTakeHomePay() {
        return 0.8 * salary;
    }

    public void printPaySlip() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Salary: " + calculateTakeHomePay());
    }
}
