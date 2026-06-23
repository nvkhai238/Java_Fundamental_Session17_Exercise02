package presentation;

import business.TaskManagement;
import model.Task;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final TaskManagement management = new TaskManagement();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========= TO-DO LIST =========");
            System.out.println("1. Them cong viec");
            System.out.println("2. Danh sach cong viec");
            System.out.println("3. Cap nhat trang thai");
            System.out.println("4. Xoa cong viec");
            System.out.println("5. Tim kiem cong viec");
            System.out.println("6. Thong ke");
            System.out.println("7. Thoat");
            System.out.print("Chon chuc nang (1-7): ");

            int choice = inputInt();
            switch (choice) {
                case 1: handleAddTask(); break;
                case 2: handleListTasks(); break;
                case 3: handleUpdateStatus(); break;
                case 4: handleDeleteTask(); break;
                case 5: handleSearchTask(); break;
                case 6: handleStatistics(); break;
                case 7:
                    System.out.println("Tam biet!");
                    return;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        }
    }

    private static void handleAddTask() {
        System.out.println("\n--- THEM CONG VIEC ---");
        String name = inputString("Nhap ten cong viec: ");
        String status = chooseStatus();

        try {
            management.addTask(name, status);
            System.out.println("Them thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi DB: " + e.getMessage());
        }
    }

    private static void handleListTasks() {
        System.out.println("\n--- DANH SACH ---");
        try {
            List<Task> tasks = management.listTasks();
            if (tasks.isEmpty()) System.out.println("Chua co cong viec nao.");
            else tasks.forEach(System.out::println);
        } catch (SQLException e) {
            System.err.println("Loi DB: " + e.getMessage());
        }
    }

    private static void handleUpdateStatus() {
        System.out.println("\n--- CAP NHAT TRANG THAI ---");
        System.out.print("Nhap ID cong viec: ");
        int id = inputInt();
        String status = chooseStatus();

        try {
            management.updateTaskStatus(id, status);
            System.out.println("Cap nhat thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi DB: " + e.getMessage());
        }
    }

    private static void handleDeleteTask() {
        System.out.println("\n--- XOA CONG VIEC ---");
        System.out.print("Nhap ID cong viec can xoa: ");
        int id = inputInt();

        try {
            management.deleteTask(id);
            System.out.println("Xoa thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi DB: " + e.getMessage());
        }
    }

    private static void handleSearchTask() {
        System.out.println("\n--- TIM KIEM ---");
        String keyword = inputString("Nhap tu khoa tim kiem: ");

        try {
            List<Task> tasks = management.searchTaskByName(keyword);
            if (tasks.isEmpty()) System.out.println("Khong tim thay ket qua.");
            else tasks.forEach(System.out::println);
        } catch (SQLException e) {
            System.err.println("Loi DB: " + e.getMessage());
        }
    }

    private static void handleStatistics() {
        System.out.println("\n--- THONG KE ---");
        try {
            int[] stats = management.taskStatistics();
            System.out.println("Da hoan thanh: " + stats[0]);
            System.out.println("Chua hoan thanh: " + stats[1]);
        } catch (SQLException e) {
            System.err.println("Loi DB: " + e.getMessage());
        }
    }

    // helper method cho viec chon trang thai de tranh loi nhap lieu
    private static String chooseStatus() {
        while (true) {
            System.out.print("Trang thai (1: chua hoan thanh, 2: da hoan thanh): ");
            int choice = inputInt();
            if (choice == 1) return "chưa hoàn thành";
            if (choice == 2) return "đã hoàn thành";
            System.out.println("Vui long chon 1 hoac 2.");
        }
    }

    private static int inputInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Du lieu sai! Vui long nhap so nguyen: ");
            }
        }
    }

    private static String inputString(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("Khong duoc de trong!");
            } else {
                return value;
            }
        }
    }
}