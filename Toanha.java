package com.example.demo.model;

public class Toanha {
    private String maToa;
    private String tenToa;
    private String diaChi;
    private String chuToa;

    public Toanha() {}

    public Toanha(String maToa, String tenToa, String diaChi, String chuToa) {
        this.maToa = maToa;
        this.tenToa = tenToa;
        this.diaChi = diaChi;
        this.chuToa = chuToa;
    }

    public String getMaToa() {
        return maToa;
    }

    public void setMaToa(String maToa) {
        this.maToa = maToa;
    }

    public String getTenToa() {
        return tenToa;
    }

    public void setTenToa(String tenToa) {
        this.tenToa = tenToa;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getChuToa() {
        return chuToa;
    }

    public void setChuToa(String chuToa) {
        this.chuToa = chuToa;
    }
}