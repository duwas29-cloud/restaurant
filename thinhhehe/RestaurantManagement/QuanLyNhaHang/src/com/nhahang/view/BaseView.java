package com.nhahang.view;

import java.util.Scanner;

import com.nhahang.dao.UserDAO;

public abstract class BaseView {
    private Scanner sc;
    private UserDAO udao;

    BaseView(Scanner sc, UserDAO udao){
        this.sc = sc;
        this.udao = udao;
    }
    public abstract void showMainMenu();

    public Scanner getScanner(){
        return this.sc;
    }

    public UserDAO getUserDAO(){
        return this.udao;
    }

}
