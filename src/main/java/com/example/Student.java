package com.example;

public class Student {
    private String name;
    private int phone;
    private String address;

    public Student() {
        System.out.println("0 arg cons..");
    }

    public Student(String name, int phone, String address) {
        this.name = name;
        this.phone = phone;
        this.address = address;
        System.out.println("3 args Constructor");
    }

    public String getName() {
        System.out.println("Getter name");
        return name;
    }

    public void setName(String name) {
        System.out.println("Setter name");
        this.name = name;
    }

    public int getPhone() {
        System.out.println("Getter Phone");
        return phone;
    }

    public void setPhone(int phone) {
        System.out.println("Setter Phone");
        this.phone = phone;
    }

    public String getAddress() {
        System.out.println("Getter Address");
        return address;
    }

    public void setAddress(String address) {
        System.out.println("Setter Address");
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", phone=" + phone +
                ", address='" + address + '\'' +
                '}';
    }
}
