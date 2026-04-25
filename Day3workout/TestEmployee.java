
abstract class Employee {
    String name;
    int id;

    
    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Abstract method
    abstract double calculateSalary();
}

// Full Time Employee
class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;   // Fixed monthly salary
    }
}

// Part Time Employee
class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;   // Salary based on hours
    }
}

// Main Class
public class TestEmployee {
    public static void main(String[] args) {

        Employee emp1 = new FullTimeEmployee("Teja", 101, 30000);
        Employee emp2 = new PartTimeEmployee("Ravi", 102, 5, 500);

        System.out.println("Full Time Salary: " + emp1.calculateSalary());
        System.out.println("Part Time Salary: " + emp2.calculateSalary());
    }
}