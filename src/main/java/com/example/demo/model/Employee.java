package com.example.demo.model;

import java.util.Objects;

public class Employee {
    private Integer employeeId;
    private String name;
    private String position;

    public Employee() {}

    public Employee(Integer employeeId, String name, String position) {
        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
    }

    //getters
    public Integer getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getPosition() { return position; }

    //setters
    public void setEmployeeId(Integer employeeId) { this.employeeId = employeeId; }
    public void setName(String name) { this.name = name; }
    public void setPosition(String position) { this.position = position; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee other)) return false;
        return employeeId != null && employeeId.equals(other.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(employeeId);
    }

    @Override
    public String toString() {
        return "Employee: id=" + employeeId + ", name='" + name + "', position='" + position;
    }
}