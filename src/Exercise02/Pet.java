package Exercise02;

import java.util.Scanner;

public abstract class Pet {
    private String petID;
    private String petName;
    private int age;

    public Pet() {
    }

    public Pet(String petID, String petName, int age) {
        this.petID = petID;
        this.petName = petName;
        this.age = age;
    }

    public String getPetID() {
        return petID;
    }

    public void setPetID(String petID) {
        this.petID = petID;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void inputData(Scanner scanner) {
        System.out.print("Nhập mã thú cưng (Cxxx hoặc Dxxx): ");
        petID = scanner.nextLine();
        System.out.print("Nhập tên thú cưng (20-50 ký tự): ");
        petName = scanner.nextLine();
        System.out.print("Nhập tuổi thú cưng (>0): ");
        age = Integer.parseInt(scanner.nextLine());
    }

    public void displayData() {
        System.out.println("Mã: " + petID + ", Tên: " + petName + ", Tuổi: " + age);
    }

    public abstract void speak();

}
