package com.nhahang.util;

import com.nhahang.model.UserInformation;

public class UserSession {
    private static UserSession instance = null;
    private UserInformation currentUserInformation = null;

    UserSession(){};

    public static UserSession getInstance(){
        if(instance == null){
            instance = new UserSession();
        }
        return instance;    
    }

    public UserInformation getUser(){
        return this.currentUserInformation;
    }

    public void login(UserInformation userInformation){
        this.currentUserInformation = userInformation;
    }

    public void logout(){
        this.currentUserInformation = null;
    }

    public void register(UserInformation userInformation){
        this.currentUserInformation = userInformation;
    }
}
