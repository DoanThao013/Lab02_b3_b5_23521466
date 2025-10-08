package com.example.lab02_23521466;

public class Employee {
    protected String id;
    protected String name;

    public Employee() { }

    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getID() { return id; }
    public void setID(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double tinhLuong() { return 0; }

    @Override
    public String toString(){
        return id + " - " + name;
    }
}
