import java.util.Scanner;

public class ProjectManagement {
    static Employee[] employees = new Employee[100];
    static Project[] projects = new Project[100];

    static int empIndex = 0;
    static int proIndex = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("===== QUẢN LÝ DỰ ÁN =====");
            System.out.println("1. Quản lý nhân viên");
            System.out.println("2. Quản lý dự án");
            System.out.println("3. Thoát");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> employeeMenu(scanner);
                case 2 -> projectMenu(scanner);
                case 3 -> System.exit(0);
            }
        }
    }
    static void employeeMenu(Scanner scanner) {
        while (true) {
            System.out.println("===== QUẢN LÝ NHÂN VIÊN =====");
            System.out.println("1. Thêm");
            System.out.println("2. Hiển thị");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Tìm theo tên");
            System.out.println("6. Sắp xếp lương giảm dần");
            System.out.println("7. Thoát");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> {
                    Employee e = new Employee();
                    e.inputData(scanner, employees, empIndex);
                    employees[empIndex++] = e;
                }
                case 2 -> {
                    for (int i = 0; i < empIndex; i++) {
                        employees[i].displayData();
                    }
                }
                case 7 -> { return; }
            }
        }
    }
    static void projectMenu(Scanner scanner) {
        while (true) {
            System.out.println("===== QUẢN LÝ DỰ ÁN =====");
            System.out.println("1. Thêm");
            System.out.println("2. Hiển thị");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Thêm nhân viên vào dự án");
            System.out.println("6. Tìm theo tên");
            System.out.println("7. Thống kê role");
            System.out.println("8. Dự án gần kết thúc");
            System.out.println("9. Thoát");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> {
                    Project p = new Project();
                    p.inputData(scanner, projects, proIndex, employees, empIndex);
                    projects[proIndex++] = p;
                }
                case 2 -> {
                    for (int i = 0; i < proIndex; i++) {
                        projects[i].displayData();
                    }
                }
                case 9 -> {
                    return;
                }
            }
        }
    }
}
