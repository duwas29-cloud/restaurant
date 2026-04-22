package com.nhahang.model;

import java.time.LocalDate;
import java.math.BigDecimal;
import com.nhahang.model.UserBase;

public class UserInformation extends UserBase{
    private BigDecimal salary;
    private Integer workingdaynumber;
    private LocalDate last_checkin_date;
    private String roletype;
    private String status;
    private String workingstatus;

    public UserInformation(Integer id, 
                            String username, 
                            String password, 
                            String fullname,
                            LocalDate birthday,
                            String phonenumber,
                            BigDecimal salary,
                            Integer workingdaynumber,
                            LocalDate last_checkin_date,
                            String rolename,
                            String roletype,
                            String status,
                            String workingstatus)
    {
        super(id, username, password, fullname, birthday, phonenumber, rolename);
        this.salary = salary;
        this.workingdaynumber = workingdaynumber;
        this.last_checkin_date = last_checkin_date;
        this.roletype = roletype;
        this.status = status;
        this.workingstatus = workingstatus;
    }

    public BigDecimal getSalary(){
        return this.salary;
    }

    public Integer getWorkingDayNumber(){
        return this.workingdaynumber;
    }

    public LocalDate getLastCheckinDate(){
        return this.last_checkin_date;
    }

    public String getRoleType(){
        return this.roletype;
    }

    public String getStatus(){
        return this.status;
    }

    public String getWorkingStatus(){
        return this.workingstatus;
    }

    public void setSalary(BigDecimal salary){
        this.salary = salary;
    }

    public void setWorkingDayNumber(Integer workingdaynumber){
        this.workingdaynumber = workingdaynumber;
    }

    public String toString(){
        return Integer.toString(super.getId()) 
        + " " + super.getFullName() 
        + " " + super.getBirthDay()
        + " " + super.getPhoneNumbeer()
        + " " + this.getSalary()
        + " " + this.getWorkingDayNumber()
        + " " + this.getLastCheckinDate()
        + " " + super.getRoleName()
        + " " + this.getRoleType()
        + " " + this.getStatus()
        + " " + this.getWorkingStatus();
    }

    private String truncate(String text, int length){
        if (text == null) return "N/A";
        return (text.length() > length) ? text.substring(0, length - 2) + ".." : text;
    }

    public String toTableLine(){
        String format = "| %-2s | %-20s | %-12s | %-10s | %-12s | %-4s | %-7s | %-17s | %-7s | %-8s |";
        
        return String.format(format,
                super.getId(),
                truncate(super.getFullName(), 20),
                super.getBirthDay(),
                super.getPhoneNumbeer(),
                this.getSalary(),
                this.getWorkingDayNumber(),
                truncate(super.getRoleName(), 7),
                truncate(this.getRoleType(), 17),
                truncate(this.getStatus(), 7),
                truncate(this.getWorkingStatus(), 8)
        );
    }

    public static void printHeader(){
        String headerFormat = "| %-2s | %-20s | %-12s | %-10s | %-12s | %-4s | %-7s | %-17s | %-7s | %-8s |";
        
        String divider = "+----+----------------------+--------------+------------+--------------+------+---------+-------------------+---------+----------+";
        
        System.out.println(divider);
        System.out.printf(headerFormat + "%n", 
                        "ID", "Ho Ten", "Ngay Sinh", "SDT", "Luong", "Cong", "Chuc vu", "Loai", "Tr.Thai", "Lam viec");
        System.out.println(divider);
    }

    public static void printFooter(){
        String divider = "+----+----------------------+--------------+------------+--------------+------+---------+-------------------+---------+----------+";
        System.out.println(divider);
    }
}
