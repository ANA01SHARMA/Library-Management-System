package com.library.model;

import java.sql.Date;

public class IssuedBook {
    private int studentRegId;
    private String studentName;
    private int serialNo;
    private String bookName;
    private Date issueDate;
    private int durationDays;

    public IssuedBook() {}

    public IssuedBook(int studentRegId, String studentName, int serialNo, String bookName, Date issueDate, int durationDays) {
        this.studentRegId = studentRegId;
        this.studentName = studentName;
        this.serialNo = serialNo;
        this.bookName = bookName;
        this.issueDate = issueDate;
        this.durationDays = durationDays;
    }

    public int getStudentRegId() { return studentRegId; }
    public void setStudentRegId(int studentRegId) { this.studentRegId = studentRegId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public int getSerialNo() { return serialNo; }
    public void setSerialNo(int serialNo) { this.serialNo = serialNo; }

    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }

    public Date getIssueDate() { return issueDate; }
    public void setIssueDate(Date issueDate) { this.issueDate = issueDate; }

    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
}
