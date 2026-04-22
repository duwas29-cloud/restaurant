package com.nhahang.view;

import com.nhahang.model.Food;
import com.nhahang.dao.RecipeD;
import com.nhahang.model.Category;
import com.nhahang.model.Warehouse;
import com.nhahang.dao.FoodD;       
import com.nhahang.dao.CategoryD;  
import com.nhahang.dao.WarehouseD;  

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class FoodManagementView {
  
    private void showAllFood() {
    System.out.println("\n=== DANH SÁCH THỰC ĐƠN ===");
    List<Food> list = foodD.getAllFoods();
    int point = 1;
        for (Food f : list) {
            System.out.println(point + " - " + f.displayFood()); 
            point++;
        }
    }
private void addNewFood() {
    System.out.println("\n=== THÊM MÓN ĂN MỚI ===");
    String name;
    while (true) {
        System.out.print("Nhập tên món: ");
        name = sc.nextLine().trim();
        if (foodD.isFoodExists(name)) {
            System.out.println("Tên món ăn này đã tồn tại");
        } else if (name.isEmpty()) {
            System.out.println("Tên không được để trống.");
        } else {
            break; 
        }
    }
    
    double price = 0;
    while (true) {
        System.out.print("Nhập giá: ");
        String priceStr = sc.nextLine().trim();
        try {
            price = Double.parseDouble(priceStr); 
            if (price < 0) {
                System.out.println("Giá không được là số âm");
            } else {
                break; 
            }
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng chỉ nhập số (VD: 50000)");
        }
    }
    
    System.out.println("--- Chọn danh mục ---");
    List<Category> categories = categoryD.getAllCategories();
    for (Category c : categories) {
        System.out.println("ID: " + c.getId() + " - " + c.getCategoryName());
    }

    int catId = 0;
    while (true) {
        System.out.print("Chọn ID danh mục phía trên: ");
        String catStr = sc.nextLine().trim();
        try {
            catId = Integer.parseInt(catStr);
            boolean idTonTai = false;
            for (Category c : categories) {
                if (c.getId() == catId) {
                    idTonTai = true;
                    break;
                }
            }
            
            if (idTonTai) {
                break; 
            } else {
                System.out.println("ID danh mục không tồn tại trong danh sách");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng chỉ nhập số ID");
        }
    }
    
    System.out.print("Trạng thái ([A] Available / [O] Out of Stock): ");
    String statusInput = sc.nextLine().trim();
    String status = (statusInput.equalsIgnoreCase("A")) ? "Available" : "Out of Stock";
    
    Food f = new Food(name, price, catId, status);
   
    int newFoodId = foodD.insertAndGetId(f);
    
    if (newFoodId != -1) {
        System.out.println("\nHãy nhập công thức cho món này:");
        List<Integer> selectedIngredientIds = new ArrayList<>(); // id nguyên liệu đã chọn
        while (true) {
            List<Warehouse> khoHang = warehouseD.getAllWarehouse();
            boolean conNguyenLieuDeChon = false;

            for (Warehouse w : khoHang) {
                if (!selectedIngredientIds.contains(w.getId())) { 
                    System.out.println("ID: " + w.getId() + " | " + w.getIngredientName() + " (Đơn vị: " + w.getUnit() + ")");
                    conNguyenLieuDeChon = true;
                }
            }

            if (!conNguyenLieuDeChon) {
                System.out.println(">>> Bạn đã thêm tất cả nguyên liệu trong kho vào công thức này");
                break;
            }
            
            System.out.print("\nNhập ID nguyên liệu :");
            int ingId = sc.nextInt();
            sc.nextLine(); 
            
            if (ingId == 0) {
                System.out.println(">>> Đã hoàn tất nhập công thức");
                break;
            }
            
            if (selectedIngredientIds.contains(ingId)) {
                System.out.println("Lỗi: Nguyên liệu này đã có trong công thức rồi");
                continue;
            }

            Warehouse w = warehouseD.getById(ingId);
            if (w == null) {
                System.out.println("Lỗi: ID nguyên liệu không tồn tại");
                continue;
            }
            
            double qtyReq = 0;
            while (true) {
                System.out.print("Nhập số lượng [" + w.getIngredientName() + "] cần dùng (" + w.getUnit() + "): ");
                String qtyStr = sc.nextLine().trim();
                try {
                    qtyReq = Double.parseDouble(qtyStr);
                    if (qtyReq <= 0) {
                        System.out.println("Lỗi: Số lượng phải lớn hơn 0");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Lỗi: Vui lòng chỉ nhập số");
                }
            }

            RecipeD recipeD = new RecipeD();
            if (recipeD.insertRecipeItem(newFoodId, ingId, qtyReq)) {
                System.out.println("Đã thêm " + qtyReq + " " + w.getUnit() + " " + w.getIngredientName() + " vào công thức.");

              selectedIngredientIds.add(ingId);
            } else {
                System.out.println("Lỗi khi lưu nguyên liệu này vào Database");
            }
        }
        
        for (Category c : categories) {
            if (c.getId() == catId) f.setCategoryName(c.getCategoryName());
        }
        System.out.println("\nThông tin món vừa tạo:");
        System.out.println(f.displayFood());
        
    } else {
        System.out.println("Thêm món thất bại. Kiểm tra lại kết nối Database");
    }
}
private void updateFood() {
    showAllFood();
    System.out.print("\nNhập ID món cần sửa: ");
    int id = sc.nextInt(); sc.nextLine();
    
    Food currentFood = foodD.getById(id);
    if(currentFood == null){
        System.out.println("Không tìm thấy món ăn với Id này! ");
        return;
    }
    System.out.println("--- Đang sửa món: " + currentFood.getFoodName() + " ---");
    System.out.println("(Để trống nếu không muốn thay đổi)");
    System.out.print("Tên mới [" + currentFood.getFoodName() + "]: ");
    String newName = sc.nextLine();
    if (newName.trim().isEmpty()) {
        newName = currentFood.getFoodName();
    }
    System.out.print("Giá mới [" + currentFood.getPrice() + "]: ");
    String priceInput = sc.nextLine();
    double newPrice;
    if (priceInput.trim().isEmpty()) {
        newPrice = currentFood.getPrice(); 
    } else {
        newPrice = Double.parseDouble(priceInput);
    }
    System.out.print("Trạng thái mới [" + currentFood.getStatus() + "] (1: Available, 2: Out of Stock): ");
    String statusInput = sc.nextLine();
    String newStatus = currentFood.getStatus();
    if (!statusInput.trim().isEmpty()) {
        newStatus = statusInput.equals("1") ? "Available" : "Out of Stock";
    }
    Food f = new Food(id, newName, newPrice, currentFood.getCategoryId(), newStatus);
    if (foodD.update(f)) {
        System.out.println(" Cập nhật thành công");
        System.out.println(f.displayFood());
    } else {
        System.out.println("Cập nhật thất bại");
    }
}

private void deleteFood() {
    showAllFood();
    System.out.print("\nNhập ID món muốn xóa: ");
    int id = sc.nextInt();
    if (foodD.delete(id)) {
        System.out.println("Xóa thành công");
    } else {
        System.out.println("Xóa thất bại");
    }
}

private void showAllWarehouse() {
    System.out.println("\n--- TÌNH TRẠNG KHO HÀNG ---");
    List<Warehouse> list = warehouseD.getAllWarehouse();
    for (Warehouse w : list) {
        System.out.println(w.toString());
    }
}

private void addNewWarehouseItem() {
    System.out.println("\n--- THÊM NGUYÊN LIỆU MỚI ---");
    String name;
    while(true){
        System.out.println("Nhâp tên nguyên liệu: ");
        name = sc.nextLine().trim();
        if(warehouseD.isIngredientExists(name)){
            System.out.println("Tên nguyên liệu này đã tồn tại");
        }
        else if(name.isEmpty()){
            System.out.println("Tên không được để trống");
        }
        else {
            break;
        }
    }
    double qty = 0;
    while (true) {
        System.out.print("Số lượng ban đầu: "); 
        String qtyInput = sc.nextLine().trim();
        
        try {
            qty = Double.parseDouble(qtyInput);
            if (qty < 0) {
                System.out.println("Số lượng không được là số âm");
            } else {
                break; // Hợp lệ thì thoát vòng lặp
            }
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng chỉ nhập số (VD: 15.5)");
        }
    }
    String unit;
    while (true) {
        System.out.print("Đơn vị (kg, lon, thùng...): "); 
        unit = sc.nextLine().trim();
        if (unit.isEmpty()) {
            System.out.println("Đơn vị tính không được để trống");
        } else {
            break;
        }
    }
    Warehouse w = new Warehouse(name, qty, unit);
    if (warehouseD.insert(w)) { 
        System.out.println("Thêm nguyên liệu thành công");
        System.out.println(">>> " + name + " | " + qty + " " + unit);
    } else {
        System.out.println("Thất bại (Kiểm tra lại kết nối DB)");
    }
    
}

private void updateWarehouseItem() {
    showAllWarehouse();
    System.out.print("\nNhập ID nguyên liệu cần sửa: ");
    int id = sc.nextInt(); 
    sc.nextLine();
    Warehouse current = warehouseD.getById(id);
    if (current == null) {
        System.out.println("Không tìm thấy nguyên liệu với ID này");
        return;
    }
    System.out.println("--- Đang sửa nguyên liệu: " + current.getIngredientName() + " ---");
    System.out.println("(Nhấn Enter để giữ nguyên giá trị cũ)");
    System.out.print("Tên mới [" + current.getIngredientName() + "]: ");
    String newName = sc.nextLine().trim();
    if (newName.isEmpty()) {
        newName = current.getIngredientName(); 
    }
    double newQty = current.getQuantity(); 
    while (true) {
        System.out.print("Số lượng mới [" + current.getQuantity() + "]: ");
        String qtyInput = sc.nextLine().trim();
        
        if (qtyInput.isEmpty()) {
            break; 
        }
        try {
            newQty = Double.parseDouble(qtyInput);
            if (newQty < 0) {
                System.out.println("Số lượng không được âm");
            } else {
                break;
            }
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng chỉ nhập số hợp lệ");
        }
    }
    System.out.print("Đơn vị mới [" + current.getUnit() + "]: ");
    String newUnit = sc.nextLine().trim();
    if (newUnit.isEmpty()) {
        newUnit = current.getUnit(); 
    }
    Warehouse w = new Warehouse(id, newName, newQty, newUnit);
    if (warehouseD.update(w)) {
        System.out.println("Cập nhật kho thành công");
        System.out.println(">>> " + w.getIngredientName() + " | " + w.getQuantity() + " " + w.getUnit());
    } else {
        System.out.println("Cập nhật thất bại");
    }
}

private void deleteWarehouseItem() {
    showAllWarehouse();
    System.out.print("ID nguyên liệu cần xóa: ");
    int id = sc.nextInt();
    sc.nextLine();
    if (warehouseD.delete(id)) {
        System.out.println("Thành công.");
    } else {
        System.out.println("Thất bại.");
    }
}



private void showAllCategories() {
    System.out.println("\n=== DANH SÁCH DANH MỤC MÓN ĂN ===");
    List<Category> list = categoryD.getAllCategories();
    if (list.isEmpty()) {
        System.out.println("Chưa có danh mục nào trong hệ thống.");
    } else {
        System.out.printf("%-5s | %-20s\n", "ID", "Tên Danh Mục");
        System.out.println("---------------------------");
        for (Category c : list) {
            System.out.printf("%-5d | %-20s\n", c.getId(), c.getCategoryName());
        }
    }
}

private void addNewCategory() {
    System.out.println("=== THÊM DANH MỤC MỚI ===");
    String name;
    while (true) {
        System.out.print("Nhập tên danh mục: ");
        name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Lỗi: Tên danh mục không được để trống");
        } else if (categoryD.isCategoryExists(name)) {
            System.out.println("Lỗi: Danh mục '" + name + "' đã tồn tại");
        } else {
            break; 
        }
    }
    Category c = new Category(0, name);
    if (categoryD.insert(c)) { 
        System.out.println("Thêm danh mục thành công");
    } else {
        System.out.println("Thêm thất bại (Kiểm tra lại kết nối DB)");
    }
}

private void updateCategory() {
    showAllCategories();
    System.out.print("\nNhập ID danh mục cần sửa: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Nhập tên mới cho danh mục: ");
    String newName = sc.nextLine().trim();

    Category c = new Category(id, newName);
    if (categoryD.update(c)) {
        System.out.println("Cập nhật thành công");
    } else {
        System.out.println("Cập nhật thất bại (Kiểm tra lại ID)");
    }
}

private void deleteCategory() {
    showAllCategories();
    System.out.print("\nNhập ID danh mục muốn xóa: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Bạn có chắc chắn muốn xóa? (Y/N): ");
    String confirm = sc.nextLine();
    if (confirm.equalsIgnoreCase("Y")) {
        if (categoryD.delete(id)) {
            System.out.println(">>> Xóa thành công!");
        } else {
            System.out.println(">>> Không thể xóa! (Danh mục có thể đang chứa món ăn)");
        }
    }
}
    private Scanner sc = new Scanner(System.in);
    private FoodD foodD = new FoodD();
    private CategoryD categoryD = new CategoryD();
    private WarehouseD warehouseD = new WarehouseD();

    
    public void menu() {
        int choice;
        do {
            System.out.println("\n========= QUẢN LÝ MENU VÀ KHO =========");
            System.out.println("1. Quản lý menu");
            System.out.println("2. Quản lý kho");
            System.out.println("3. Quản lý danh mục");
            System.out.println("0. Quay lại");
            
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                
                case 1:
                    int choiceMenu;
                    do{ 
                    
                        System.out.println("\n========= QUẢN LÝ MENU =========");
                        System.out.println("1. Xem toàn bộ menu");
                        System.out.println("2. Thêm món ăn mới");
                        System.out.println("3. Sửa thông tin món ăn");
                        System.out.println("4. Xóa một món ăn");
                        System.out.println("0. Quay lại");
                        
                        
                        choiceMenu = sc.nextInt();
                        sc.nextLine();
                        
                        switch(choiceMenu) {
                            case 1:showAllFood();
                                break;
                            case 2:addNewFood();
                                break;
                            case 3:updateFood();
                                break;
                            case 4:deleteFood();
                                break;
                            case 0: 
                                 break;
                            default: System.out.println("Lựa chọn không đúng, hãy chọn lại");

                        }      
                    } while (choiceMenu != 0);

                    
                    break;
                case 2:  
                    int choiceWarehouse;
                    do{ 
                        System.out.println("\n========= QUẢN LÝ KHO =========");
                        System.out.println("1. Xem toàn bộ kho");
                        System.out.println("2. Thêm nguyên liệu mới");
                        System.out.println("3. Sửa thông tin nguyên liệu");
                        System.out.println("4. Xóa nguyên liệu");
                        System.out.println("0. Quay lại");
                        
                        choiceWarehouse = sc.nextInt();
                        sc.nextLine();
                        
                        switch(choiceWarehouse) {
                            case 1:showAllWarehouse();
                                break;
                            case 2:addNewWarehouseItem();
                                break;
                            case 3:updateWarehouseItem();
                                break;
                            case 4:deleteWarehouseItem();
                                break;
                            case 0: 
                                 break;
                            default: System.out.println("Lựa chọn không đúng, hãy chọn lại");

                        }      
                    } while (choiceWarehouse != 0);
                    break;
                case 3:int choiceCategory;
                    do{ 
                        System.out.println("\n========= QUẢN LÝ DANH MỤC =========");
                        System.out.println("1. Xem danh sách");
                        System.out.println("2. Thêm danh mục");
                        System.out.println("3. Sửa danh mục");
                        System.out.println("4. Xóa danh mục");
                        System.out.println("0. Quay lại");
                        
                        choiceCategory = sc.nextInt();
                        sc.nextLine();
                        
                        switch(choiceCategory) {
                            case 1:showAllCategories();
                                break;
                            case 2:addNewCategory();
                                break;
                            case 3:updateCategory();
                                break;
                            case 4: deleteCategory();
                                break;
                            case 0: 
                                 break;
                            default: System.out.println("Lựa chọn không đúng, hãy chọn lại");

                        }      
                    } while (choiceCategory != 0);
                    break;
                case 0: break;
                default: System.out.println("Lựa chọn không đúng, hãy chọn lại");
            }
        } while (choice != 0);
    }

}