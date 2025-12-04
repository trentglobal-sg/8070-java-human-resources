import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");


        // Uses the default constructor
        // to create an new employee
        Employee alan = new Employee("Alan",
                "Manager",
                "alan@asd.com",
                "123456",
                7500,
                14);
//        alan.printPayslip();

        PartTimeEmployee ben = new PartTimeEmployee(
                "Ben",
                "Sales Clerk",
                "ben@asd.com",
                "1234567",
                60,
                40
        );
//        ben.printPaySlip();

        // Have an ArrayList of employees, regardless of if they are PartTime or FullTimeEmployee
        // and display their payslip
        ArrayList<GenericEmployee> employeeDatabase = new ArrayList<>();
        employeeDatabase.add(ben);
        employeeDatabase.add(alan);
        for (GenericEmployee e : employeeDatabase) {
            // if we look at this code,
            // without running it we have no idea
            // what e could be
            // but Java when the program is running
            // what e is actually is and use
            // the version of printPaySlip
            e.printPaySlip();
        }
    }

    // Java supports method overloading
    public static int addTwo(int x, int y) {
        return x + y;
    }

    public static double addTwo(double d1, double d2) {
        return d1 + d2;
    }
 }
