package com.nhahang.model;

public class BanAn {
    private int id;
    private int soBan;
    private String trangThai;

    public BanAn() {
    }

    public BanAn(int id, int soBan, String trangThai) {
        this.id = id;
        this.soBan = soBan;
        this.trangThai = trangThai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSoBan() {
        return soBan;
    }

    public void setSoBan(int soBan) {
        this.soBan = soBan;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    @Override
    public String toString() {
        return "Ban so " + soBan + " - Trang thai: " + (trangThai.equals("Empty") ? "Trong" : "Co khach");
    }
}