class Employee {
    String name;
    double salary;

    // Constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to display employee details
    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }
}

public class Organization {
    public static void main(String[] args) {

        // Creating employee objects
        Employee emp1 = new Employee("John", 50000);
        Employee emp2 = new Employee("Mary", 60000);
        Employee emp3 = new Employee("David", 45000);

        // Displaying salaries
        emp1.display();
        emp2.display();
        emp3.display();
    }
}
