package com.example.numberfindinggame.model;

public class ChonKieuChoi {
    private String ma;
    private String tenKieuChoi;
    private String chuThich;

    @Override
    public String toString() {
        return "ChonKieuChoi{" +
                "ma='" + ma + '\'' +
                ", tenKieuChoi='" + tenKieuChoi + '\'' +
                ", chuThich='" + chuThich + '\'' +
                '}';
    }

    public ChonKieuChoi() {
    }

    public ChonKieuChoi(String ma, String tenKieuChoi, String chuThich) {
        this.ma = ma;
        this.tenKieuChoi = tenKieuChoi;
        this.chuThich = chuThich;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTenKieuChoi() {
        return tenKieuChoi;
    }

    public void setTenKieuChoi(String tenKieuChoi) {
        this.tenKieuChoi = tenKieuChoi;
    }

    public String getChuThich() {
        return chuThich;
    }

    public void setChuThich(String chuThich) {
        this.chuThich = chuThich;
    }
}
