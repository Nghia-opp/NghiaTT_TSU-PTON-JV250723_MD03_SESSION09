package Exersice01;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do{
            System.out.println("***********************QUẢN LÝ SINH VIÊN***********************");
            System.out.println("1. Hiển thị danh sách sinh viên");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên theo mã sinh viên");
            System.out.println("4. Xóa sinh viên theo mã sinh viên");
            System.out.println("5. Tìm sinh viên theo tên sinh viên");
            System.out.println("6. Thoát");
            System.out.print("Lưu chọn của bạn: ");
            choice = scanner.nextInt();
            switch(choice){
                case 1 -> displayAllStudents();
                case 2 -> addStudent();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> searchStudentByName();
                case 6 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        }while (choice != 6);
    }
    private static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên trống.");
        } else {
            for (Student student : students) {
                student.displayData();
                System.out.println("------------------------");
            }
        }
    }
    private static void addStudent() {
        Student student = new Student();
        student.inputData(scanner);
        students.add(student);
        System.out.println("Thêm sinh viên thành công.");
    }
    private static void updateStudent() {
        System.out.print("Nhập mã sinh viên cần cập nhật: ");
        String id = scanner.nextLine();
        Student student = findStudentById(id);
        if (student != null) {
            student.inputData(scanner);
            System.out.println("Cập nhật thành công.");
        } else {
            System.out.println("Mã sinh viên không tồn tại.");
        }
    }

    private static void deleteStudent() {
        System.out.print("Nhập mã sinh viên cần xóa: ");
        String id = scanner.nextLine();
        Student student = findStudentById(id);
        if (student != null) {
            students.remove(student);
            System.out.println("Xóa thành công.");
        } else {
            System.out.println("Mã sinh viên không tồn tại.");
        }
    }

    private static void searchStudentByName() {
        System.out.print("Nhập tên sinh viên cần tìm: ");
        String name = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (Student student : students) {
            if (student.getStudentName().toLowerCase().contains(name)) {
                student.displayData();
                System.out.println("------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sinh viên.");
        }
    }

    private static Student findStudentById(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }
}
