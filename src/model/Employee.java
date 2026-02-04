package model;

public class Employee {
    private int empId;
    private String name;
    private String department;
    private String designation;

    public Employee(int empId, String name, String department, String designation) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.designation = designation;
    }

    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
}
