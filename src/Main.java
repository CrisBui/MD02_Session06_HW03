import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] plates = new String[0]; // Mảng động ban đầu chưa chứa biển số nào
        int choice;

        // Regex định dạng biển số xe: 2 chữ số tỉnh + 1 chữ cái + dấu '-' + 3 chữ số + dấu '.' + 2 chữ số
        // Ví dụ khớp: 30F-123.45, 51A-999.99
        String plateRegex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";

        do {
            System.out.println("\n******************** QUẢN LÝ BIỂN SỐ XE ********************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Vui lòng nhập một số từ 1 đến 6: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // Xóa bộ nhớ đệm

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển số xe muốn thêm: ");
                    int n = scanner.nextInt();
                    scanner.nextLine(); // Xóa bộ nhớ đệm

                    plates = new String[n];
                    for (int i = 0; i < n; i++) {
                        while (true) {
                            System.out.print("Nhập biển số xe thứ " + (i + 1) + " (VD: 30F-123.45): ");
                            String inputPlate = scanner.nextLine().trim().toUpperCase(); // Tự động viết hoa chữ cái

                            if (Pattern.matches(plateRegex, inputPlate)) {
                                plates[i] = inputPlate;
                                break;
                            }
                            System.out.println("Lỗi: Biển số xe không đúng định dạng mẫu (2 số + 1 chữ + '-' + 3 số + '.' + 2 số)!");
                        }
                    }
                    System.out.println("=> Thêm thành công danh sách biển số xe.");
                    break;

                case 2:
                    if (plates.length == 0) {
                        System.out.println("=> Danh sách trống. Hãy chọn chức năng 1 để nhập liệu!");
                        break;
                    }
                    System.out.println("--- DANH SÁCH BIỂN SỐ XE ---");
                    for (int i = 0; i < plates.length; i++) {
                        System.out.println((i + 1) + ". " + plates[i]);
                    }
                    break;

                case 3:
                    if (plates.length == 0) {
                        System.out.println("=> Danh sách trống!");
                        break;
                    }
                    System.out.print("Nhập chính xác biển số xe cần tìm: ");
                    String searchPlate = scanner.nextLine().trim().toUpperCase();

                    boolean foundExact = false;
                    for (int i = 0; i < plates.length; i++) {
                        if (plates[i].equals(searchPlate)) {
                            System.out.println("=> Tìm thấy biển số \"" + searchPlate + "\" tại vị trí số " + (i + 1) + " trong danh sách.");
                            foundExact = true;
                            break;
                        }
                    }
                    if (!foundExact) {
                        System.out.println("=> Không tìm thấy biển số xe \"" + searchPlate + "\" nào khớp.");
                    }
                    break;

                case 4:
                    if (plates.length == 0) {
                        System.out.println("=> Danh sách trống!");
                        break;
                    }
                    System.out.print("Nhập mã tỉnh cần lọc (VD: 30, 29, 51): ");
                    String provinceCode = scanner.nextLine().trim();

                    // Kiểm tra đầu vào mã tỉnh phải là 2 chữ số bằng Regex ngắn
                    if (!Pattern.matches("^[0-9]{2}$", provinceCode)) {
                        System.out.println("=> Lỗi: Mã tỉnh phải gồm đúng 2 chữ số!");
                        break;
                    }

                    // Sử dụng StringBuilder để gom kết quả tìm kiếm tối ưu
                    StringBuilder resultBuilder = new StringBuilder();
                    int countProvince = 0;

                    for (String plate : plates) {
                        // Cắt 2 ký tự đầu tiên của biển số xe để so sánh mã tỉnh
                        if (plate.substring(0, 2).equals(provinceCode)) {
                            resultBuilder.append("- ").append(plate).append("\n");
                            countProvince++;
                        }
                    }

                    if (countProvince > 0) {
                        System.out.println("=> Tìm thấy " + countProvince + " biển số thuộc mã tỉnh " + provinceCode + ":");
                        System.out.print(resultBuilder.toString());
                    } else {
                        System.out.println("=> Không tìm thấy biển số nào thuộc mã tỉnh " + provinceCode + ".");
                    }
                    break;

                case 5:
                    if (plates.length == 0) {
                        System.out.println("=> Danh sách trống!");
                        break;
                    }

                    // Thuật toán Bubble Sort sắp xếp mảng String theo thứ tự tăng dần Alphabet
                    for (int i = 0; i < plates.length - 1; i++) {
                        for (int j = 0; j < plates.length - i - 1; j++) {
                            // Hàm compareTo trả về số dương nếu chuỗi trước lớn hơn chuỗi sau
                            if (plates[j].compareTo(plates[j + 1]) > 0) {
                                String temp = plates[j];
                                plates[j] = plates[j + 1];
                                plates[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("=> Đã sắp xếp danh sách biển số tăng dần thành công. Chọn chức năng 2 để xem kết quả.");
                    break;

                case 6:
                    System.out.println("Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại mục từ 1 đến 6.");
            }
        } while (choice != 6);

        scanner.close();
    }
}