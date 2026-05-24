import java.util.Scanner;

public class Employee {
    private String employeeId;
    private String employeeName;
    private Role role;
    private double salary;
    public Employee() {}
    public Employee(String employeeId, String employeeName, Role role, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }
    public void inputData(Scanner scanner, Employee[] arrEmp, int index) {

        while (true) {
            System.out.print("Enter Employee ID (E0001): ");
            String id = scanner.nextLine();

            boolean exists = false;
            for (int i = 0; i < index; i++) {
                if (arrEmp[i].employeeId.equals(id)) {
                    exists = true;
                    break;
                }
            }

            if (!exists && id.matches("E\\d{4}")) {
                this.employeeId = id;
                break;
            }
            System.out.println("Invalid or duplicated ID!");
        }

        while (true) {
            System.out.print("Name (6-30 chars): ");
            String name = scanner.nextLine();
            if (name.length() >= 6 && name.length() <= 30) {
                this.employeeName = name;
                break;
            }
        }

        System.out.print("Role (DEV/TESTER/PM/BA): ");
        this.role = Role.valueOf(scanner.nextLine());

        while (true) {
            System.out.print("Salary > 0: ");
            double sal = Double.parseDouble(scanner.nextLine());
            if (sal > 0) {
                this.salary = sal;
                break;
            }
        }
    }

    public void displayData() {
        System.out.println(employeeId + " | " + employeeName + " | " + role + " | " + salary);
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
