package com.example.numberfindinggame.model;

public class KieuChoi {
    private String maNguoiDung;
    private int timMinMax;
    private int lamToan;
    private Long ngayCapNhat;
    private Long ngayTao;

    @Override
    public String toString() {
        return "KieuChoi{" +
                "maNguoiDung='" + maNguoiDung + '\'' +
                ", timMinMax=" + timMinMax +
                ", lamToan=" + lamToan +
                ", ngayCapNhat=" + ngayCapNhat +
                ", ngayTao=" + ngayTao +
                '}';
    }

    public KieuChoi() {
    }

    public String getMaNguoiDung() {
        return maNguoiDung;
    }

    public void setMaNguoiDung(String maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
    }

    public int getTimMinMax() {
        return timMinMax;
    }

    public void setTimMinMax(int timMinMax) {
        this.timMinMax = timMinMax;
    }

    public int getLamToan() {
        return lamToan;
    }

    public void setLamToan(int lamToan) {
        this.lamToan = lamToan;
    }

    public Long getNgayCapNhat() {
        return ngayCapNhat;
    }

    public void setNgayCapNhat(Long ngayCapNhat) {
        this.ngayCapNhat = ngayCapNhat;
    }

    public Long getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Long ngayTao) {
        this.ngayTao = ngayTao;
    }

    public KieuChoi(String maNguoiDung, int timMinMax, int lamToan, Long ngayCapNhat, Long ngayTao) {
        this.maNguoiDung = maNguoiDung;
        this.timMinMax = timMinMax;
        this.lamToan = lamToan;
        this.ngayCapNhat = ngayCapNhat;
        this.ngayTao = ngayTao;
    }
}
