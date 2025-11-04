import java.util.*;
class Employee {
    String name;
    int id;
    double hoursWorked;
    double hourlyRate;
    Employee(String name, int id, double hoursWorked, double hourlyRate) {
        this.name = name;
        this.id = id;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}
class Payroll {
    ArrayList<Employee> employees = new ArrayList<>();
    void addEmployee(Employee e) {
        employees.add(e);
    }
    void generateReport() {
        System.out.println("\n--- Payroll Report ---");
        for (Employee e : employees) {
            System.out.println(e.name + " (ID: " + e.id + ") Salary: ₹" + e.calculateSalary());
        }
    }
}
public class EmployeePayroll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Payroll payroll = new Payroll();
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("ID: ");
            int id = sc.nextInt();
            System.out.print("Hours Worked: ");
            double h = sc.nextDouble();
            System.out.print("Hourly Rate: ");
            double r = sc.nextDouble();
            sc.nextLine();
            payroll.addEmployee(new Employee(name, id, h, r));
        }
        payroll.generateReport();
        sc.close();
    }
}
