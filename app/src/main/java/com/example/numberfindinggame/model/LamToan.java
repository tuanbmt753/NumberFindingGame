package com.example.numberfindinggame.model;

public class LamToan {

    private String phepTinh;
    private String ketQua;
    private String dapAn;
    private boolean daHoanThanh;

    public LamToan() {
    }

    public LamToan(String phepTinh, String ketQua, String dapAn) {
        this.phepTinh = phepTinh;
        this.ketQua = ketQua;
        this.dapAn = dapAn;
        this.daHoanThanh = false;
    }

    public String getPhepTinh() {
        return phepTinh;
    }

    public void setPhepTinh(String phepTinh) {
        this.phepTinh = phepTinh;
    }

    public String getKetQua() {
        return ketQua;
    }

    public void setKetQua(String ketQua) {
        this.ketQua = ketQua;
    }

    public String getDapAn() {
        return dapAn;
    }

    public void setDapAn(String dapAn) {
        this.dapAn = dapAn;
    }

    public boolean isDaHoanThanh() {
        return daHoanThanh;
    }

    public void setDaHoanThanh(boolean daHoanThanh) {
        this.daHoanThanh = daHoanThanh;
    }
}