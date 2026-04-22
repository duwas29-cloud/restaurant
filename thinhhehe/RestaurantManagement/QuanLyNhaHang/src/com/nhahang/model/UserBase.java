package com.nhahang.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class UserBase {
    private Integer id;
    private String username;
    private String password;
    private String fullname;
    private LocalDate birthday;
    private String phonenumber;
    private String rolename;

    public UserBase(Integer id, 
                    String username, 
                    String password, 
                    String fullname,
                    LocalDate birthday,
                    String phonenumber,
                    String rolename){
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.birthday = birthday;
        this.phonenumber = phonenumber;
        this.rolename = rolename;
    }

    public Integer getId(){
        return this.id;
    }

    public String getUserName(){
        return this.username;
    }

    public String getPassword(){
        return this.password;
    }

    public String getFullName(){
        return this.fullname;
    }

    public LocalDate getBirthDay(){
        return this.birthday;
    }

    public String getPhoneNumbeer(){
        return this.phonenumber;
    }

    public String getRoleName(){
        return this.rolename;
    }

    public void setPassWord(String password){
        this.password = password;
    }

    public void setFullName(String fullname){
        this.fullname = fullname;
    }

    public void setBirthDay(LocalDate birthday){
        this.birthday = birthday; 
    }

    public void setPhoneNumber(String phonenumber){
        this.phonenumber = phonenumber;
    }

    public void setRoleName(String rolename){
        this.rolename = rolename;
    }
}
