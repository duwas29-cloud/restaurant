package com.nhahang.util;

import com.nhahang.dao.UserDAO;

public class Utilities {
	public static boolean containsSpecialChars(String input){
		if(input == null) return false;
		return !input.matches("[a-zA-Z0-9À-ỹà-ỹ\s]+$");
	}

	public static boolean isValidPhoneNumber(String input){
		if(input == null) return false;
		return input.matches("[0-9]{8,15}");
	}

	public static boolean isPositiveInteger(String input){
		if(input == null) return false;
		return input.matches("[1-9][0-9]*");
	}

	public static boolean isNullOrEmpty(String input){
		return input == null || input.trim().isEmpty();
	}

	public static boolean hasExactLength(Integer n, String input) {
		if (input == null) return false;
		return input.trim().length() == n;
	}

    public static boolean hasMinLength(Integer n, String input) {
		if (input == null) return false;
		return input.trim().length() >= n;
	}

	public static boolean isPositiveDouble(String input){
		if(input == null) return false;
		return input.matches("([1-9][0-9]*|0)(\\.[0-9]+)?");
	}

    public static boolean containsAtSymbol(String input){
		if(input == null) return false;
		return input.contains("@");
	}

	public static void startAccountMonitor(Integer userId){
    Thread monitorThread = new Thread(() -> {
        try{
            while(true){
                if(!UserDAO.isAccountActive(userId) && !UserDAO.isUserAdmin(userId)){ 
                    System.out.println("\nTAI KHOAN DA BI ADMIN KHOA!");
                    System.out.println("Ung dung se tu dong dong sau 3 giay...");
					UserDAO.updateUserOfflineStatic(userId);
                    Thread.sleep(3000);
                    System.exit(0);
                }
                
                Thread.sleep(5000); 
            }
        } catch(InterruptedException e){
			System.out.println("InterruptedException caught in lambda " + e);
        }
    });

    monitorThread.setDaemon(true); 
    monitorThread.start();
}
}
