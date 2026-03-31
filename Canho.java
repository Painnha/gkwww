package com.example.demo.model;

public class Canho {
    private String maCanHo;
    private String tenCanHo;
    private double giaThue;
    private double dienTich;
    private String hinhAnh;
    private String maToa;

    public Canho() {}

    public Canho(String maCanHo, String tenCanHo, double giaThue,
                 double dienTich, String hinhAnh, String maToa) {
        this.maCanHo = maCanHo;
        this.tenCanHo = tenCanHo;
        this.giaThue = giaThue;
        this.dienTich = dienTich;
        this.hinhAnh = hinhAnh;
        this.maToa = maToa;
    }

    public String getMaCanHo() {
        return maCanHo;
    }

    public void setMaCanHo(String maCanHo) {
        this.maCanHo = maCanHo;
    }

    public String getTenCanHo() {
        return tenCanHo;
    }

    public void setTenCanHo(String tenCanHo) {
        this.tenCanHo = tenCanHo;
    }

    public double getGiaThue() {
        return giaThue;
    }

    public void setGiaThue(double giaThue) {
        this.giaThue = giaThue;
    }

    public double getDienTich() {
        return dienTich;
    }

    public void setDienTich(double dienTich) {
        this.dienTich = dienTich;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public String getMaToa() {
        return maToa;
    }

    public void setMaToa(String maToa) {
        this.maToa = maToa;
    }
}