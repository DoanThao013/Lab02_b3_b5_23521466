package com.example.lab02_23521466;


public class EmployeeFullTime extends Employee {

    public EmployeeFullTime() { }

    public EmployeeFullTime(String id, String name) {
        super(id, name);
    }

    @Override
    public double tinhLuong() {
        return 500.0;
    }

    @Override
    public String toString() {
        return super.toString() + " --> FullTime = " + tinhLuong();
    }
}
