package Exersice01;

import java.util.Scanner;

public class Student {
    private int studentID;
    private String studentName;
    private int studentAge;
    private String speciality;

    public Student() {
    }

    public Student(int studentID, String studentName, int studentAge, String speciality) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.studentAge = studentAge;
        this.speciality = speciality;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public void inputData(Scanner scanner){
        System.out.print("Nhap MaSV: ");
        studentID = scanner.nextInt();
        System.out.print("Nhap tenSV: ");
        studentName = scanner.next();
        System.out.print("Nhap tuoi: ");
        studentAge = scanner.nextInt();
        System.out.print("Nhap chuyen nganh: ");
        speciality = scanner.next();
    }
    public void displayData(){
        System.out.println("MaSV: " + studentID + "Ten SV: " + studentName + "Tuoi: " + studentAge + "Chuyen nganh: " + speciality);
    }

    public String getStudentId() {
        return String.valueOf(studentID);
    }
}
