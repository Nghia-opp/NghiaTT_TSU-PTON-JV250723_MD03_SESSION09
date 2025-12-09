package Exercise02;

import java.util.ArrayList;
import java.util.Scanner;

public class PetManagement {
    private static ArrayList<Pet> petList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("********** QUẢN LÝ THÚ CƯNG **********");
            System.out.println("1. Hiển thị danh sách thú cưng");
            System.out.println("2. Thêm mới thú cưng");
            System.out.println("3. Xoá thú cưng");
            System.out.println("4. Sửa thông tin thú cưng");
            System.out.println("5. Tìm kiếm thú cưng");
            System.out.println("6. Thoát");
            System.out.print("Lưu chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> showPets();
                case 2 -> addPet();
                case 3 -> deletePet();
                case 4 -> updatePet();
                case 5 -> searchPet();
                case 6 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 6);
    }

    private static void showPets() {
        for (Pet pet : petList) {
            pet.displayData();
            pet.speak();
        }
    }

    private static void addPet() {
        System.out.print("Thêm thú cưng loại nào? (1-Dog, 2-Cat): ");
        int type = Integer.parseInt(scanner.nextLine());
        Pet pet = (type == 1) ? new Dog() : new Cat();
        pet.inputData(scanner);
        petList.add(pet);
        System.out.println("Thêm thành công.");
    }

    private static void deletePet() {
        System.out.print("Nhập mã thú cưng cần xoá: ");
        String id = scanner.nextLine();
        petList.removeIf(p -> p.getPetID().equalsIgnoreCase(id));
        System.out.println("Xoá thành công nếu mã tồn tại.");
    }

    private static void updatePet() {
        System.out.print("Nhập mã thú cưng cần sửa: ");
        String id = scanner.nextLine();
        for (Pet pet : petList) {
            if (pet.getPetID().equalsIgnoreCase(id)) {
                pet.inputData(scanner);
                System.out.println("Cập nhật thành công.");
                return;
            }
        }
        System.out.println("Không tìm thấy thú cưng.");
    }

    private static void searchPet() {
        System.out.print("Nhập mã thú cưng cần tìm: ");
        String id = scanner.nextLine();
        for (Pet pet : petList) {
            if (pet.getPetID().equalsIgnoreCase(id)) {
                pet.displayData();
                pet.speak();
                return;
            }
        }
        System.out.println("Không tìm thấy thú cưng.");
    }

}
