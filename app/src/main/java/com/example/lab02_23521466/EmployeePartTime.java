package com.example.lab02_23521466;

public class EmployeePartTime extends Employee {

    public EmployeePartTime() { }

    public EmployeePartTime(String id, String name) {
        super(id, name);
    }

    @Override
    public double tinhLuong() {
        return 150.0;
    }

    @Override
    public String toString() {
        return super.toString() + " --> PartTime = " + tinhLuong();
    }
}
