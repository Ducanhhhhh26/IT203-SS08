import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentManager manager = new studentManager(100);
        int choice = 0;

        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Sắp xếp");
            System.out.println("6. Thống kê");
            System.out.println("9. Thoát");
            System.out.print("Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số (1-9)!");
                choice = -1; // gán giá trị sai để vào default
            }

            switch (choice) {
                case 1:
                    System.out.print("Mã SV: ");
                    String id = sc.nextLine();
                    System.out.print("Họ tên: ");
                    String name = sc.nextLine();
                    System.out.print("Tuổi: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Giới tính: ");
                    String gender = sc.nextLine();
                    System.out.print("Toán: ");
                    double m = Double.parseDouble(sc.nextLine());
                    System.out.print("Lý: ");
                    double p = Double.parseDouble(sc.nextLine());
                    System.out.print("Hóa: ");
                    double c = Double.parseDouble(sc.nextLine());

                    if (manager.addStudent(new Student(id, name, age, gender, m, p, c)))
                        System.out.println("Thêm thành công!");
                    else
                        System.out.println("Thêm thất bại!");
                    break;

                case 2:
                    manager.displayAll();
                    break;

                case 3:
                    System.out.print("Nhập tên cần tìm: ");
                    manager.searchByName(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Nhập mã SV cần xóa: ");
                    if (manager.delete(sc.nextLine()))
                        System.out.println("Đã xóa!");
                    else
                        System.out.println("Không tìm thấy!");
                    break;

                case 5:
                    manager.sortByAvgDesc();
                    System.out.println("Đã sắp xếp theo điểm giảm dần");
                    break;

                case 6:
                    manager.statistic();
                    break;

                case 9:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("⚠️ Lựa chọn không hợp lệ! Vui lòng nhập từ 1 đến 9.");
            }

        } while (choice != 9);
    }
}
