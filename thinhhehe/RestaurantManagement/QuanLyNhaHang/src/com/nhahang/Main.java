package com.nhahang;

import java.util.Scanner;

import com.nhahang.dao.UserDAO;
import com.nhahang.view.AuthView;
import com.nhahang.view.UserView;
import com.nhahang.util.UserSession;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAO udao = new UserDAO();
        while(true){
            AuthView authView = new AuthView(sc, udao);
            authView.showMainMenu();
            UserView userView = new UserView(sc, udao, UserSession.getInstance().getUser());
            userView.showMainMenu();
        }
        //sc.close();
    }
}
