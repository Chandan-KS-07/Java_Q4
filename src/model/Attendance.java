package model;

import java.sql.Date;

public class Attendance {
    private int empId;
    private Date date;
    private String status;

    public Attendance(int empId, Date date, String status) {
        this.empId = empId;
        this.date = date;
        this.status = status;
    }

    public int getEmpId() { return empId; }
    public Date getDate() { return date; }
    public String getStatus() { return status; }
}
