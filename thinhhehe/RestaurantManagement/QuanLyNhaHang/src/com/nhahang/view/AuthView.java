package com.nhahang.view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import com.nhahang.dao.UserDAO;
import com.nhahang.model.AdminInformation;
import com.nhahang.model.UserInformation;
import com.nhahang.util.UserSession;
import com.nhahang.util.Utilities;

import org.mindrot.jbcrypt.BCrypt;

public class AuthView extends BaseView {
    String username;
    String password;
    String fullname;
    String birthday;
    String phonenumber;
    String salary;
    String rolename;

    public AuthView(Scanner sc, UserDAO udao){
        super(sc, udao);
    }

    public void showMainMenu(){
        while(true){
            System.out.println("\n======= MainMenu =======");
            System.out.println("1. Dang nhap");
            System.out.println("2. Dang ki");

            String tempInput ="";

            Integer choice = null;
            while(choice == null){
                System.out.print("Nhap lua chon (1-2): ");
                String input = super.getScanner().nextLine().trim();
                tempInput = input;
                if(input.equals("*2502#")){
                    System.out.println("\n======= AdminRegister =======");
                    do{
                        System.out.print("Nhap Username (Nhap -1 de quay lai): ");
                        username = super.getScanner().nextLine().trim();
                        if(username.equals("-1")) break;
                        if(Utilities.isNullOrEmpty(username)){
                            System.out.println("Username khong duoc de trong.");
                        }
                        else if(Utilities.containsSpecialChars(username)){
                            System.out.println("Username khong chua cac ki tu dac biet.");
                        }
                    } while(Utilities.isNullOrEmpty(username) || Utilities.containsSpecialChars(username));

                    if(username.equals("-1")) break;

                    do{
                        System.out.print("Nhap Password (Nhap -1 de quay lai): ");
                        password = super.getScanner().nextLine().trim();
                        if(password.equals("-1")) break;
                        if(Utilities.isNullOrEmpty(password)){
                            System.out.println("Password khong duoc de trong");
                        }
                        else if(Utilities.containsSpecialChars(password)){
                            System.out.println("Password khong chua cac ki tu dac biet.");
                        }
                        else if(!Utilities.hasMinLength(6, password)){
                            System.out.println("Password chua toi thieu 6 ki tu.");
                        }
                    } while(Utilities.isNullOrEmpty(password) || Utilities.containsSpecialChars(password) || !Utilities.hasMinLength(6, password));

                    if(password.equals("-1")) break;

                    String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

                    do{
                        System.out.print("Nhap Fullname (Nhap -1 de quay lai): ");
                        fullname = super.getScanner().nextLine().trim();
                        if(fullname.equals("-1")) break;
                        if(Utilities.isNullOrEmpty(fullname)){
                            System.out.println("Fullname khong duoc de trong.");
                        }
                    } while(fullname.isEmpty());

                    if(fullname.equals("-1")) break;

                    LocalDate birthday = null;
                    boolean birthdayBreak = false;
                    while(birthday == null){
                        System.out.print("Nhap ngay sinh (dd/MM/yyyy) (Nhap -1 de quay lai): ");
                        String birthdayInput = super.getScanner().nextLine().trim();
                        if(birthdayInput.equals("-1")) { birthdayBreak = true; break; }
                        try{
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                            birthday = LocalDate.parse(birthdayInput, formatter);
                        } catch(Exception e){
                            System.out.println("Dinh dang ngay sinh khong hop le.");
                        }
                    }
                    if(birthdayBreak) break;

                    do{
                        System.out.print("Nhap So dien thoai (Nhap -1 de quay lai): ");
                        phonenumber = super.getScanner().nextLine().trim();
                        if(phonenumber.equals("-1")) break;
                        if(Utilities.isNullOrEmpty(phonenumber)){
                            System.out.println("So dien thoai khong duoc de trong.");
                        }
                        else if(Utilities.containsSpecialChars(phonenumber)){
                            System.out.println("So dien thoai khong chua ki tu dac biet.");
                        }
                        else if(!Utilities.hasExactLength(10, phonenumber)){
                            System.out.println("So dien thoai phai co do dai la 10.");
                        }
                        else if(!Utilities.isValidPhoneNumber(phonenumber)){
                            System.out.println("So dien thoai khong hop le.");
                        }
                    } while(Utilities.isNullOrEmpty(phonenumber) || Utilities.containsSpecialChars(phonenumber) || !Utilities.hasExactLength(10, phonenumber) || !Utilities.isValidPhoneNumber(phonenumber));

                    if(phonenumber.equals("-1")) break;

                    if(username == null || hashedPassword == null || fullname == null || birthday == null || phonenumber == null ||
                        username.trim().isEmpty() || hashedPassword.trim().isEmpty() || fullname.trim().isEmpty() || phonenumber.trim().isEmpty()){
                        System.out.println("Thong tin dang ky khong hop le.");
                        continue;
                    }

                    if(super.getUserDAO().registerUserAdmin(username, hashedPassword, fullname, birthday, phonenumber)){
                        AdminInformation userI = super.getUserDAO().authenticateUserAdmin(username, hashedPassword);
                        System.out.println("Dang ki thanh cong! Xin chao " + userI.getFullName());
                    }
                    else{
                        System.out.println("Sai username hoac password hoac fullname hoac ngay sinh hoac so dien thoai!");
                    }
                    break;
                }
                else{
                    try{
                        choice = Integer.parseInt(input);
                        if(choice < 1 || choice > 2){
                            System.out.println("Lua chon khong hop le. Vui long nhap 1 hoac 2.");
                            choice = null;
                        }
                    } catch(NumberFormatException e){
                        System.out.println("Vui long nhap so hop le.");
                    }
                }
            }
            if(!tempInput.equals("*2502#")){
                switch(choice){
                    case 1:
                        System.out.println("\n======= Dang nhap he thong ========");
                        do{
                            System.out.print("Username (Nhap -1 de quay lai): ");
                            username = super.getScanner().nextLine().trim();
                            if(username.equals("-1")) break;
                            if(Utilities.containsSpecialChars(username)){
                                System.out.println("Vui long go lai");
                            }
                        } while(Utilities.containsSpecialChars(username));

                        if(username.equals("-1")) break;

                        do{
                            System.out.print("Password (Nhap -1 de quay lai): ");
                            password = super.getScanner().nextLine().trim();
                            if(password.equals("-1")) break;
                            if(Utilities.containsSpecialChars(password)){
                                System.out.println("Vui long go lai");
                            }
                        } while(Utilities.containsSpecialChars(password));

                        if(password.equals("-1")) break;

                        if(Utilities.isNullOrEmpty(username) && Utilities.isNullOrEmpty(password)){
                            System.out.println("Username hoac password khong hop le.");
                            continue;
                        }

                        String userName = super.getUserDAO().getUserUserName(username);
                        if(!(userName != null && BCrypt.checkpw(password, super.getUserDAO().getUserHashedPassword(username)))){
                            System.out.println("Sai tai khoan hoac mat khau");
                            continue;
                        }

                        UserInformation userNAme = super.getUserDAO().getUser(username);
                        if(userNAme.getWorkingStatus().equals("INACTIVE") && !UserDAO.isUserAdmin(userNAme.getId())){
                            System.out.println("Tai khoan da bi khoa, vui long lien he Admin");
                            continue;
                        }

                        UserInformation user = super.getUserDAO().authenticateUser(username);

                        if(user != null){
                            UserSession.getInstance().login(user);
                            System.out.println("Dang nhap thanh cong! Xin chao " + user.getFullName());
                            getUserDAO().updateUserOnline(user.getId());
                            Utilities.startAccountMonitor(user.getId());
                            return;
                        }
                        else{
                            System.out.println("Sai username hoac password!");
                        }
                        break;

                    case 2:
                        System.out.println("\n======= Dang ki tai khoan ========");
                        do{
                            System.out.print("Nhap Username (Nhap -1 de quay lai): ");
                            username = super.getScanner().nextLine().trim();
                            if(username.equals("-1")) break;
                            if(Utilities.isNullOrEmpty(username)){
                                System.out.println("Username khong duoc de trong.");
                            }
                            else if(Utilities.containsSpecialChars(username)){
                                System.out.println("Username khong chua cac ki tu dac biet.");
                            }
                        } while(Utilities.isNullOrEmpty(username) || Utilities.containsSpecialChars(username));

                        if(username.equals("-1")) break;

                        do{
                            System.out.print("Nhap Password (Nhap -1 de quay lai): ");
                            password = super.getScanner().nextLine().trim();
                            if(password.equals("-1")) break;
                            if(Utilities.isNullOrEmpty(password)){
                                System.out.println("Password khong duoc de trong");
                            }
                            else if(Utilities.containsSpecialChars(password)){
                                System.out.println("Password khong chua cac ki tu dac biet.");
                            }
                            else if(!Utilities.hasMinLength(6, password)){
                                System.out.println("Password chua toi thieu 6 ki tu.");
                            }
                        } while(Utilities.isNullOrEmpty(password) || Utilities.containsSpecialChars(password) || !Utilities.hasMinLength(6, password));

                        if(password.equals("-1")) break;

                        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

                        do{
                            System.out.print("Nhap Fullname (Nhap -1 de quay lai): ");
                            fullname = super.getScanner().nextLine().trim();
                            if(fullname.equals("-1")) break;
                            if(Utilities.isNullOrEmpty(fullname)){
                                System.out.println("Fullname khong duoc de trong.");
                            }
                        } while(fullname.isEmpty());

                        if(fullname.equals("-1")) break;

                        LocalDate birthday = null;
                        boolean birthdayBreak = false;
                        while(birthday == null){
                            System.out.print("Nhap ngay sinh (dd/MM/yyyy) (Nhap -1 de quay lai): ");
                            String birthdayInput = super.getScanner().nextLine().trim();
                            if(birthdayInput.equals("-1")) { birthdayBreak = true; break; }
                            try{
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                birthday = LocalDate.parse(birthdayInput, formatter);
                            } catch(Exception e){
                                System.out.println("Dinh dang ngay sinh khong hop le.");
                            }
                        }
                        if(birthdayBreak) break;

                        do{
                            System.out.print("Nhap So dien thoai (Nhap -1 de quay lai): ");
                            phonenumber = super.getScanner().nextLine().trim();
                            if(phonenumber.equals("-1")) break;
                            if(Utilities.isNullOrEmpty(phonenumber)){
                                System.out.println("So dien thoai khong duoc de trong.");
                            }
                            else if(Utilities.containsSpecialChars(phonenumber)){
                                System.out.println("So dien thoai khong chua ki tu dac biet.");
                            }
                            else if(!Utilities.hasExactLength(10, phonenumber)){
                                System.out.println("So dien thoai phai co do dai la 10.");
                            }
                            else if(!Utilities.isValidPhoneNumber(phonenumber)){
                                System.out.println("So dien thoai khong hop le.");
                            }
                        } while(Utilities.isNullOrEmpty(phonenumber) || Utilities.containsSpecialChars(phonenumber) || !Utilities.hasExactLength(10, phonenumber) || !Utilities.isValidPhoneNumber(phonenumber));

                        if(phonenumber.equals("-1")) break;

                        if(username == null || hashedPassword == null || fullname == null || birthday == null || phonenumber == null ||
                            username.trim().isEmpty() || hashedPassword.trim().isEmpty() || fullname.trim().isEmpty() || phonenumber.trim().isEmpty()){
                            System.out.println("Thong tin dang ky khong hop le.");
                            continue;
                        }

                        if(super.getUserDAO().registerUser(username, hashedPassword, fullname, birthday, phonenumber)){
                            UserInformation userI = super.getUserDAO().authenticateUser(username, hashedPassword);
                            System.out.println("Dang ki thanh cong! Xin chao " + userI.getFullName());
                        }
                        else{
                            System.out.println("Sai username hoac password hoac fullname hoac ngay sinh hoac so dien thoai!");
                        }
                        break;
                    default: return;
                }
            }
            else{
                continue;
            }
        }
    }

    public static void logout(){
        UserSession.getInstance().logout();
    }
}
