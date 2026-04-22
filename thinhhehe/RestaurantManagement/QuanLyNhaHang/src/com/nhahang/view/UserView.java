package com.nhahang.view;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

import com.nhahang.dao.UserDAO;
import com.nhahang.model.UserInformation;

public class UserView extends BaseView {
    private UserInformation user;
    private ThanhToanView thanhToanView = new ThanhToanView();
    private LichSuHoaDonView lichSuHoaDonView = new LichSuHoaDonView();
    private ThongKeDoanhThuView thongKeDoanhThuView = new ThongKeDoanhThuView();

    public UserView(Scanner sc, UserDAO udao, UserInformation user){
        super(sc, udao);
        this.user = user;
    }

    public void showMainMenu(){
        if(user.getRoleName().equals("Admin")){
            Integer isAdminLogOut = 0;
            while(!isAdminLogOut.equals(1)){
                System.out.println("\n======= AdminMainMenu =======");
                System.out.println("1. Lay danh sach thong tin cua tat ca nhan vien");
                System.out.println("2. Kich hoat tai khoan cua mot nhan vien");
                System.out.println("3. Thay doi luong cua mot tai khoan nhan vien");
                System.out.println("4. Thay doi vai tro cua mot tai khoan nhan vien");
                System.out.println("5. Khoa tai khoan mot nhan vien");
                System.out.println("6. Sap xep ca lam cho cac nhan vien");
                System.out.println("7. Dang xuat tai khoan");

                Integer choice = null;
                while(choice == null){
                    System.out.print("Nhap lua chon (1-7): ");
                    String input = super.getScanner().nextLine();
                    if(input.trim().equals("-1")) break;
                    try{
                        choice = Integer.parseInt(input);
                        if(choice < 1 || choice > 7){
                            System.out.println("Lua chon khong hop le. Vui long nhap tu 1 den 7.");
                            choice = null;
                        }
                    } catch(NumberFormatException e){
                        System.out.println("Vui long nhap so hop le.");
                    }
                }
                switch(choice){
                    case 1:{
                        ArrayList<UserInformation> lui = super.getUserDAO().getAllUsersExceptAdmin();
                        if(lui == null || lui.isEmpty()){
                            System.out.println("Khong co nhan vien nao trong he thong.");
                        } 
                        else{
                            UserInformation.printHeader();
                            for(UserInformation ui : lui){
                                System.out.println(ui.toTableLine());
                            }
                            UserInformation.printFooter();
                        }
                        break;
                    }
                    // case 2:{
                    //     ArrayList<UserInformation> lui = super.getUserDAO().getAllUsersExceptAdmin();
                    //     if(lui == null || lui.isEmpty()){
                    //         System.out.println("Khong co nhan vien nao de hien thi.");
                    //         break;
                    //     }
                    //     UserInformation.printHeader();
                    //     for(UserInformation ui : lui){
                    //         System.out.println(ui.toTableLine());
                    //     }
                    //     UserInformation.printFooter();
                    //     System.out.print("Nhap ho ten nhan vien (Nhap -1 de quay lai): ");
                    //     String fullname = super.getScanner().nextLine().trim();
                    //     if(fullname.equals("-1")) break;
                    //     if(fullname.isEmpty()){
                    //         System.out.println("Ho ten khong duoc de trong.");
                    //         break;
                    //     }
                    //     UserInformation ui = super.getUserDAO().getUser(fullname);
                    //     if(ui == null){
                    //         System.out.println("Khong tim thay nhan vien voi ten nay.");
                    //     } 
                    //     else{
                    //         System.out.println(ui.toTableLine());
                    //     }
                    //     break;
                    // }
                    case 2:{
                        ArrayList<UserInformation> lui = super.getUserDAO().getAllUsersExceptAdmin();
                        if(lui == null || lui.isEmpty()){
                            System.out.println("Khong co nhan vien nao de kich hoat tai khoan.");
                            break;
                        }
                        UserInformation.printHeader();
                        for(UserInformation ui : lui){
                            System.out.println(ui.toTableLine());
                        }
                        UserInformation.printFooter();
                        Integer id = null;
                        while(id == null){
                            System.out.print("Nhap id nhan vien muon thay doi (Nhap -1 de quay lai): ");
                            String idInput = super.getScanner().nextLine();
                            if(idInput.trim().equals("-1")) break;
                            try{
                                id = Integer.parseInt(idInput);
                            } catch(NumberFormatException e){
                                System.out.println("Id khong hop le.");
                            }
                        }
                        if(id == null) break;
                        UserInformation userUI = super.getUserDAO().getUser(id);
                        if(userUI == null){
                            System.out.println("Khong tim thay nhan vien voi id nay.");
                            break;
                        }
                        if(super.getUserDAO().updateUserWorkingStatus(id, userUI)){
                            System.out.println("Da kich hoat tai khoan nhan vien");
                        } 
                        else{
                            System.out.println("Loi he thong");
                        }
                        break;
                    }
                    case 3:{
                        ArrayList<UserInformation> lui = super.getUserDAO().getAllUsersExceptAdmin();
                        if(lui == null || lui.isEmpty()){
                            System.out.println("Khong co nhan vien nao de thay doi luong.");
                            break;
                        }
                        UserInformation.printHeader();
                        for(UserInformation ui : lui){
                            System.out.println(ui.toTableLine());
                        }
                        UserInformation.printFooter();
                        Integer id = null;
                        while(id == null){
                            System.out.print("Nhap id nhan vien muon thay doi (Nhap -1 de quay lai): ");
                            String idInput = super.getScanner().nextLine();
                            if(idInput.trim().equals("-1")) break;
                            try{
                                id = Integer.parseInt(idInput);
                            } catch(NumberFormatException e){
                                System.out.println("Id khong hop le.");
                            }
                        }
                        if(id == null) break;
                        System.out.print("Nhap luong muon thay doi (Nhap -1 de quay lai): ");
                        String salaryInput = super.getScanner().nextLine();
                        if(salaryInput.trim().equals("-1")) break;
                        BigDecimal salary = null;
                        try{
                            salary = new BigDecimal(salaryInput);
                            if(salary.compareTo(BigDecimal.ZERO) < 0){
                                System.out.println("Luong phai lon hon hoac bang 0.");
                                break;
                            }
                        } catch(NumberFormatException e){
                            System.out.println("Luong khong hop le.");
                            break;
                        }
                        UserInformation userUI = super.getUserDAO().getUser(id);
                        if(userUI == null){
                            System.out.println("Khong tim thay nhan vien voi id nay.");
                            break;
                        }
                        if(super.getUserDAO().updateUserSalary(id, salary, userUI)){
                            System.out.println("Da cap nhap luong nhan vien");
                        } 
                        else{
                            System.out.println("Loi he thong");
                        }
                        break;
                    }
                    case 4:{
                        ArrayList<UserInformation> lui = super.getUserDAO().getAllUsersExceptAdmin();
                        if(lui == null || lui.isEmpty()){
                            System.out.println("Khong co nhan vien nao de thay doi vai tro.");
                            break;
                        }
                        UserInformation.printHeader();
                        for(UserInformation ui : lui){
                            System.out.println(ui.toTableLine());
                        }
                        UserInformation.printFooter();
                        Integer id = null;
                        while(id == null){
                            System.out.print("Nhap id nhan vien muon thay doi (Nhap -1 de quay lai): ");
                            String idInput = super.getScanner().nextLine();
                            if(idInput.trim().equals("-1")) break;
                            try{
                                id = Integer.parseInt(idInput);
                            } catch(NumberFormatException e){
                                System.out.println("Id khong hop le.");
                            }
                        }
                        if(id == null) break;
                        System.out.println("1. Them vai tro");
                        System.out.println("2. Xoa vai tro");
                        System.out.println("3. Thoat");

                        choice = null;
                        while(choice == null){
                            System.out.print("Nhap lua chon (1-3): ");
                            String input = super.getScanner().nextLine();
                            if(input.trim().equals("-1")) break;
                            try{
                                choice = Integer.parseInt(input);
                                if(choice < 1 || choice > 3){
                                    System.out.println("Lua chon khong hop le. Vui long nhap tu 1 den 2.");
                                    choice = null;
                                }
                            } catch(NumberFormatException e){
                                System.out.println("Vui long nhap so hop le.");
                            }
                        }
                        
                        switch(choice){
                            case 1:{
                                System.out.println("Vai tro hop le: QuanLyKho, QuanLyDatBan");
                                System.out.print("Nhap vai tro muon thay doi (Nhap -1 de quay lai): ");
                                String rolename = super.getScanner().nextLine();
                                if(rolename.trim().equals("-1")) break;
                                if(rolename.isEmpty()){
                                    System.out.println("Vai tro khong duoc de trong.");
                                    break;
                                }
                                if(!rolename.equals("QuanLyKho") && !rolename.equals("QuanLyDatBan")){
                                    System.out.println("Vai tro khong hop le.");
                                    break;
                                }
                                UserInformation userUI = super.getUserDAO().getUser(id);
                                if(userUI == null){
                                    System.out.println("Khong tim thay nhan vien voi id nay.");
                                    break;
                                }
                                if(super.getUserDAO().updateUserRoleName(id, rolename, userUI)){
                                    System.out.println("Da thay doi vai tro nhan vien");
                                } 
                                else{
                                    System.out.println("Loi he thong");
                                }
                                break;
                            }
                            case 2:{
                                UserInformation userUI = super.getUserDAO().getUser(id);
                                if(super.getUserDAO().deleteUserRoleName(id, null, userUI)){
                                    System.out.println("Da thay doi vai tro nhan vien");
                                } 
                                else{
                                    System.out.println("Loi he thong");
                                }
                                break;
                            }
                            case 3:
                                break;
                        }
                        break;
                    }
                    case 5:{
                        ArrayList<UserInformation> lui = super.getUserDAO().getAllUsersExceptAdmin();
                        if(lui == null || lui.isEmpty()){
                            System.out.println("Khong co nhan vien nao de khoa.");
                            break;
                        }
                        UserInformation.printHeader();
                        for(UserInformation ui : lui){
                            System.out.println(ui.toTableLine());
                        }
                        UserInformation.printFooter();
                        Integer id = null;
                        while(id == null){
                            System.out.print("Nhap id nhan vien muon khoa (Nhap -1 de quay lai): ");
                            String idInput = super.getScanner().nextLine();
                            if(idInput.trim().equals("-1")) break;
                            try{
                                id = Integer.parseInt(idInput);
                            } catch(NumberFormatException e){
                                System.out.println("Id khong hop le.");
                            }
                        }
                        if(id == null) break;
                        UserInformation userUI = super.getUserDAO().getUser(id);
                        if(userUI == null){
                            System.out.println("Khong tim thay nhan vien voi id nay.");
                            break;
                        }
                        if(super.getUserDAO().lockUser(id, userUI.getUserName())){
                            System.out.println("Da khoa tai khoan nhan vien");
                        } 
                        else{
                            System.out.println("Loi he thong");
                        }
                        break;
                    }
                    case 6:{
                        boolean isLoggout = false;
                        while(!isLoggout){
                            super.getUserDAO().printAllShifts();
                            System.out.println();
                            System.out.println("1. Them nhan vien vao ca lam hom nay");
                            System.out.println("2. Xoa nhan vien khoi ca lam hom nay");
                            System.out.println("3. Thoat");
                            choice = null;
                            while(choice == null){
                                System.out.print("Nhap lua chon (1-3): ");
                                String input = super.getScanner().nextLine();
                                try{
                                    choice = Integer.parseInt(input);
                                    if(choice < 1 || choice > 3){
                                        System.out.println("Lua chon khong hop le. Vui long nhap tu 1 den 3.");
                                        choice = null;
                                    }
                                } catch(NumberFormatException e){
                                    System.out.println("Vui long nhap so hop le.");
                                }
                            }
                            switch(choice){
                                case 1:{
                                    ArrayList<UserInformation> lui = super.getUserDAO().getAllUsersActiveExceptAdmin();
                                    if(lui == null || lui.isEmpty()){
                                        System.out.println("Khong co nhan vien nao de thay doi ca lam.");
                                        break;
                                    }
                                    UserInformation.printHeader();
                                    for(UserInformation ui : lui){
                                        System.out.println(ui.toTableLine());
                                    }
                                    UserInformation.printFooter();

                                    Integer id = null;
                                    while(id == null){
                                        System.out.print("Nhap id nhan vien muon thay doi (Nhap -1 de quay lai): ");
                                        String idInput = super.getScanner().nextLine();
                                        if(idInput.trim().equals("-1")) break;
                                        try{
                                            id = Integer.parseInt(idInput);
                                        } catch(NumberFormatException e){
                                            System.out.println("Id khong hop le.");
                                        }
                                    }
                                    if(id == null) break;
                                    UserInformation userUI = super.getUserDAO().getUser(id);
                                    if(userUI == null){
                                        System.out.println("Khong tim thay nhan vien voi id nay.");
                                        break;
                                    }

                                    Integer shiftId = null;
                                    while(shiftId == null){
                                        System.out.print("Nhap ca muon nhan vien lam(1-3) (Nhap -1 de quay lai): ");
                                        String idInput = super.getScanner().nextLine();
                                        if(idInput.trim().equals("-1")) break;
                                        try{
                                            shiftId = Integer.parseInt(idInput);
                                        } catch(NumberFormatException e){
                                            System.out.println("ca khong hop le.");
                                        }
                                    }
                                    if(shiftId == null) break;
                                    if(getUserDAO().registerUserWorkingShift(id, shiftId, LocalDate.now())){
                                        System.out.println("Da cap nhap thanh cong");
                                    }
                                    else{
                                        System.out.println("Cap nhat that bai");
                                    }
                                    break;
                                }
                                case 2:{
                                    ArrayList<UserInformation> lui = super.getUserDAO().getAllUsersActiveExceptAdmin();
                                    if(lui == null || lui.isEmpty()){
                                        System.out.println("Khong co nhan vien nao de thay doi ca lam.");
                                        break;
                                    }
                                    UserInformation.printHeader();
                                    for(UserInformation ui : lui){
                                        System.out.println(ui.toTableLine());
                                    }
                                    UserInformation.printFooter();

                                    Integer id = null;
                                    while(id == null){
                                        System.out.print("Nhap id nhan vien muon thay doi (Nhap -1 de quay lai): ");
                                        String idInput = super.getScanner().nextLine();
                                        if(idInput.trim().equals("-1")) break;
                                        try{
                                            id = Integer.parseInt(idInput);
                                        } catch(NumberFormatException e){
                                            System.out.println("Id khong hop le.");
                                        }
                                    }
                                    if(id == null) break;
                                    UserInformation userUI = super.getUserDAO().getUser(id);
                                    if(userUI == null){
                                        System.out.println("Khong tim thay nhan vien voi id nay.");
                                        break;
                                    }

                                    Integer shiftId = null;
                                    while(shiftId == null){
                                        System.out.print("Nhap ca nhan vien muon nghi(1-3) (Nhap -1 de quay lai): ");
                                        String idInput = super.getScanner().nextLine();
                                        if(idInput.trim().equals("-1")) break;
                                        try{
                                            shiftId = Integer.parseInt(idInput);
                                        } catch(NumberFormatException e){
                                            System.out.println("ca khong hop le.");
                                        }
                                    }
                                    if(shiftId == null) break;
                                    if(getUserDAO().unRegisterUserWorkingShift(id, shiftId, LocalDate.now())){
                                        System.out.println("Da cap nhap thanh cong");
                                    }
                                    else{
                                        System.out.println("Cap nhap that bai");
                                    }
                                    break;
                                }
                                case 3:
                                    isLoggout = true;
                                    break;
                                default:
                                    break;
                            }
                            continue;

                        }
                            break;
                    }
                    case 7:
                        System.out.println("Da dang xuat tai khoan");
                        isAdminLogOut = 1;
                        break;
                    default:
                        break;
                }
            }
        } 
        else{ // Staff
            Integer isStaffLogOut = 0;
            while(!isStaffLogOut.equals(1)){
                System.out.println("\n======= StaffMainMenu =======");
                System.out.println("1. Xem thong tin ca nhan");
                System.out.println("2. Diem danh cham cong");
                System.out.println("3. Quan ly kho va menu");
                System.out.println("4. Quan ly dat ban");
                System.out.println("5. Thanh toan & in hoa don");
                System.out.println("6. Xem tat ca hoa don");
                System.out.println("7. Tim hoa don theo ngay");
                System.out.println("8. Tim hoa don theo nhan vien");
                System.out.println("9. Xem chi tiet hoa don");
                System.out.println("10. Thong ke doanh thu");
                System.out.println("11. Dang xuat tai khoan");

                Integer choice = null;
                while(choice == null){
                    System.out.print("Nhap lua chon (1-11): ");
                    String input = super.getScanner().nextLine();
                    try{
                        choice = Integer.parseInt(input);
                        if(choice < 1 || choice > 11){
                            System.out.println("Lua chon khong hop le. Vui long nhap tu 1 den 11.");
                            choice = null;
                        }
                    } catch(NumberFormatException e){
                        System.out.println("Vui long nhap so hop le.");
                    }
                }
                switch(choice){
                    case 1:
                        UserInformation userUI = super.getUserDAO().getUser(user.getId());
                        System.out.println("======= Thong tin ca nhan =======");
                        System.out.println(userUI.toTableLine());
                        for(Integer i = 0; i < 1; i++) System.out.println();
                        Integer isReturn = 0;
                        while(!isReturn.equals(1)){
                            System.out.println("1. Thay doi ten");
                            System.out.println("2. Thay doi so dien thoai");
                            System.out.println("3. Thay doi ngay thang nam sinh");
                            System.out.println("4. Doi mat khau tai khoan");
                            System.out.println("5. Quay lai");
                            Integer subChoice = null;
                            while(subChoice == null){
                                System.out.print("Nhap lua chon (1-5) (Nhap -1 de quay lai): ");
                                String input = super.getScanner().nextLine();
                                if(input.trim().equals("-1")) break;
                                try{
                                    subChoice = Integer.parseInt(input);
                                    if(subChoice < 1 || subChoice > 5){
                                        System.out.println("Lua chon khong hop le. Vui long nhap tu 1 den 5.");
                                        subChoice = null;
                                    }
                                } catch(NumberFormatException e){
                                    System.out.println("Vui long nhap so hop le.");
                                }
                            }
                            switch(subChoice){
                                case 1:{
                                    System.out.println("Nhap ten muon thay doi (Nhap -1 de quay lai)");
                                    String fullname = super.getScanner().nextLine();
                                    if(fullname.trim().equals("-1")) break;
                                    if(fullname == null || fullname.trim().isEmpty()){
                                        System.out.println("Ten khong duoc de trong.");
                                        break;
                                    }
                                    if(super.getUserDAO().updateUserFullName(fullname, userUI)){
                                        System.out.println("Thay doi ten thanh cong");
                                    } 
                                    else{
                                        System.out.println("Loi he thong");
                                    }
                                    break;
                                }
                                case 2:{
                                    System.out.println("Nhap so dien thoai muon thay doi (Nhap -1 de quay lai)");
                                    String phonenumber = super.getScanner().nextLine();
                                    if(phonenumber.trim().equals("-1")) break;
                                    if(phonenumber == null || phonenumber.trim().isEmpty()){
                                        System.out.println("So dien thoai khong duoc de trong.");
                                        break;
                                    }
                                    if(super.getUserDAO().updateUserPhoneNumber(phonenumber, userUI)){
                                        System.out.println("Thay doi so dien thoai thanh cong");
                                    } 
                                    else{
                                        System.out.println("Loi he thong");
                                    }
                                    break;
                                }
                                case 3:{
                                    System.out.println("Nhap ngay thang nam sinh muon thay doi (dd/MM/yyyy) (Nhap -1 de quay lai)");
                                    String birthdayInput = super.getScanner().nextLine();
                                    if(birthdayInput.trim().equals("-1")) break;
                                    if(birthdayInput == null || birthdayInput.trim().isEmpty()){
                                        System.out.println("Ngay thang nam sinh khong duoc de trong.");
                                        break;
                                    }
                                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                    try{
                                        LocalDate birthday = LocalDate.parse(birthdayInput, formatter);
                                        if(super.getUserDAO().updateUserBirthDay(birthday, userUI)){
                                            System.out.println("Thay doi ngay thang nam sinh thanh cong");
                                        } 
                                        else{
                                            System.out.println("Loi he thong");
                                        }
                                    } catch(Exception e){
                                        System.out.println("Dinh dang ngay thang nam sinh khong hop le.");
                                    }
                                    break;
                                }
                                case 4:{
                                    System.out.println("Nhap mat khau muon thay doi (Nhap -1 de quay lai)");
                                    String password = super.getScanner().nextLine();
                                    if(password.trim().equals("-1")) break;
                                    if(password == null || password.trim().isEmpty()){
                                        System.out.println("Mat khau khong duoc de trong.");
                                        break;
                                    }
                                    if(super.getUserDAO().updateUserPassword(password, userUI)){
                                        System.out.println("Thay doi mat khau thanh cong");
                                    } 
                                    else{
                                        System.out.println("Loi he thong");
                                    }
                                    break;
                                }
                                case 5:
                                    isReturn = 1;
                                    break;
                                default:
                                    break;
                            }
                        }
                        break;
                    case 2:
                        userUI = super.getUserDAO().getUser(user.getId());
                        if(super.getUserDAO().updateUserWorkingDayNumber(userUI)){
                            System.out.println("Da diem danh ngay hom nay");
                        } 
                        else{
                            System.out.println("Ban da diem danh hom nay roi. Khong the diem danh nhieu lan trong 1 ngay.");
                        }
                        break;
                    case 3:
                        userUI = super.getUserDAO().getUser(user.getId());
                        if(super.getUserDAO().getUserRole(userUI.getId(), "QuanLyKho")){
                            FoodManagementView view = new FoodManagementView();
                            view.menu();
                        } 
                        else{
                            System.out.println("Khong co quyen");
                        }
                        break;
                    case 4:
                        userUI = super.getUserDAO().getUser(user.getId());
                        if(super.getUserDAO().getUserRole(userUI.getId(), "QuanLyDatBan")){
                            PhucVuView phucVuView = new PhucVuView();
                            phucVuView.showMenu();
                        } 
                        else{
                            System.out.println("Khong co quyen");
                        }
                        break;
                    case 5:
                        thanhToanView.thanhToan();
                        break;

                    case 6:
                        lichSuHoaDonView.hienThiTatCaHoaDon();
                        break;

                    case 7:
                        lichSuHoaDonView.timTheoNgay();
                        break;

                    case 8:
                        lichSuHoaDonView.timTheoNhanVien();
                        break;

                    case 9:
                        lichSuHoaDonView.xemChiTietHoaDon();
                        break;

                    case 10:
                        thongKeDoanhThuView.menuThongKe();
                        break;
                    case 11:
                        System.out.println("Da dang xuat tai khoan");
                        AuthView.logout();
                        getUserDAO().updateUserOffline(user.getId());
                        isStaffLogOut = 1;
                        break;
                    default:
                        break;
                }
            }
        }
    }
}
