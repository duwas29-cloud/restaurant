package com.nhahang.model;

import java.time.LocalDate;
import java.math.BigDecimal;
import com.nhahang.model.UserBase;

public class AdminInformation extends UserBase{

    public AdminInformation(Integer id, 
                            String username, 
                            String password, 
                            String fullname,
                            LocalDate birthday,
                            String phonenumber,
                            String rolename)
    {
        super(id, username, password, fullname, birthday, phonenumber, rolename);
    }
}
