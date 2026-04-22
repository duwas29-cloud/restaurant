package com.nhahang.service;

import com.nhahang.dao.ChiTietHoaDonDAO;
import com.nhahang.dao.HoaDonDAO;
import com.nhahang.model.ChiTietHoaDon;
import com.nhahang.model.HoaDon;

import java.util.Date;
import java.util.List;

public class ThanhToanService {
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private ChiTietHoaDonDAO chiTietHoaDonDAO = new ChiTietHoaDonDAO();

    public double tinhTamTinh(List<ChiTietHoaDon> dsMon) {
        double subtotal = 0;
        for (ChiTietHoaDon ct : dsMon) {
            subtotal += ct.getQuantity() * ct.getUnitPrice();
        }
        return subtotal;
    }

    public double tinhGiamGia(double subtotal, double discountPercent) {
        return subtotal * discountPercent / 100.0;
    }

    public double tinhThue(double afterDiscount, double taxPercent) {
        return afterDiscount * taxPercent / 100.0;
    }

    public double tinhTongThanhToan(double subtotal, double discount, double tax) {
        return subtotal - discount + tax;
    }

    public int lapHoaDon(int employeeId, int tableId, List<ChiTietHoaDon> dsMon, double discountPercent, double taxPercent) {
        double subtotal = tinhTamTinh(dsMon);
        double discount = tinhGiamGia(subtotal, discountPercent);
        double afterDiscount = subtotal - discount;
        double tax = tinhThue(afterDiscount, taxPercent);
        double total = tinhTongThanhToan(subtotal, discount, tax);

        HoaDon hoaDon = new HoaDon(employeeId, tableId, new Date(), subtotal, discount, tax, total, "PAID");
        int billId = hoaDonDAO.insertHoaDon(hoaDon);

        if (billId != -1) {
            for (ChiTietHoaDon ct : dsMon) {
                ct.setBillId(billId);
                ct.setLineTotal(ct.getQuantity() * ct.getUnitPrice());
                chiTietHoaDonDAO.insertChiTietHoaDon(ct);
            }
        }

        return billId;
    }
}