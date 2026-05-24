import java.time.LocalDate;
import java.util.Scanner;

public class Project {
    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Employee[] employees;
    private Status status;

    public Project() {
    }

    public Project(String projectId, String projectName, LocalDate startDate, LocalDate endDate, Employee[] employees, Status status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.employees = employees;
        this.status = status;
    }

    public void inputData(Scanner scanner, Project[] arrProject, int index,
                          Employee[] arrEmp, int empIndex) {

        while (true) {
            System.out.print("Project ID (P0001): ");
            String id = scanner.nextLine();

            boolean exists = false;
            for (int i = 0; i < index; i++) {
                if (arrProject[i].projectId.equals(id)) {
                    exists = true;
                    break;
                }
            }

            if (!exists && id.matches("P\\d{4}")) {
                this.projectId = id;
                break;
            }
        }

        while (true) {
            System.out.print("Project name (10-50 chars): ");
            String name = scanner.nextLine();

            boolean duplicate = false;
            for (int i = 0; i < index; i++) {
                if (arrProject[i].projectName.equalsIgnoreCase(name)) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate && name.length() >= 10 && name.length() <= 50) {
                this.projectName = name;
                break;
            }
        }

        this.startDate = LocalDate.now();

        while (true) {
            System.out.print("End date (YYYY-MM-DD): ");
            LocalDate end = LocalDate.parse(scanner.nextLine());

            if (!end.isBefore(startDate)) {
                this.endDate = end;
                break;
            }
        }

        this.status = Status.PLANNING;

        System.out.print("How many employees? ");
        int n = Integer.parseInt(scanner.nextLine());

        employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter employee index in system: ");
            int pos = Integer.parseInt(scanner.nextLine());
            employees[i] = arrEmp[pos];
        }
    }

    public void displayData() {
        System.out.println("Project: " + projectId + " | " + projectName);
        System.out.println("Start: " + startDate + " - End: " + endDate);
        System.out.println("Status: " + status);

        System.out.println("Employees:");
        if (employees != null) {
            for (Employee e : employees) {
                e.displayData();
            }
        }
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
