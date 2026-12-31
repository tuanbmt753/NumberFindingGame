package com.example.numberfindinggame.model;

public class KieuChoi {
    private String maNguoiDung;
    private int timMinMax;
    private int lamToan;
    private int timSoGiongNhau;
    private int timSoDaCho;
    private Long ngayCapNhatTimMinMax;
    private Long ngayCapNhatLamToan;
    private Long ngayCapNhatTimSoGiongNhau;
    private Long ngayCapNhatTimSoDaCho;
    private Long ngayTao;

    public KieuChoi() {
    }

    @Override
    public String toString() {
        return "KieuChoi{" +
                "maNguoiDung='" + maNguoiDung + '\'' +
                ", timMinMax=" + timMinMax +
                ", lamToan=" + lamToan +
                ", timSoGiongNhau=" + timSoGiongNhau +
                ", timSoDaCho=" + timSoDaCho +
                ", ngayCapNhatTimMinMax=" + ngayCapNhatTimMinMax +
                ", ngayCapNhatLamToan=" + ngayCapNhatLamToan +
                ", ngayCapNhatTimSoGiongNhau=" + ngayCapNhatTimSoGiongNhau +
                ", ngayCapNhatTimSoDaCho=" + ngayCapNhatTimSoDaCho +
                ", ngayTao=" + ngayTao +
                '}';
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

    public int getTimSoGiongNhau() {
        return timSoGiongNhau;
    }

    public void setTimSoGiongNhau(int timSoGiongNhau) {
        this.timSoGiongNhau = timSoGiongNhau;
    }

    public int getTimSoDaCho() {
        return timSoDaCho;
    }

    public void setTimSoDaCho(int timSoDaCho) {
        this.timSoDaCho = timSoDaCho;
    }

    public Long getNgayCapNhatTimMinMax() {
        return ngayCapNhatTimMinMax;
    }

    public void setNgayCapNhatTimMinMax(Long ngayCapNhatTimMinMax) {
        this.ngayCapNhatTimMinMax = ngayCapNhatTimMinMax;
    }

    public Long getNgayCapNhatLamToan() {
        return ngayCapNhatLamToan;
    }

    public void setNgayCapNhatLamToan(Long ngayCapNhatLamToan) {
        this.ngayCapNhatLamToan = ngayCapNhatLamToan;
    }

    public Long getNgayCapNhatTimSoGiongNhau() {
        return ngayCapNhatTimSoGiongNhau;
    }

    public void setNgayCapNhatTimSoGiongNhau(Long ngayCapNhatTimSoGiongNhau) {
        this.ngayCapNhatTimSoGiongNhau = ngayCapNhatTimSoGiongNhau;
    }

    public Long getNgayCapNhatTimSoDaCho() {
        return ngayCapNhatTimSoDaCho;
    }

    public void setNgayCapNhatTimSoDaCho(Long ngayCapNhatTimSoDaCho) {
        this.ngayCapNhatTimSoDaCho = ngayCapNhatTimSoDaCho;
    }

    public Long getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Long ngayTao) {
        this.ngayTao = ngayTao;
    }

    public KieuChoi(String maNguoiDung, int timMinMax, int lamToan, int timSoGiongNhau, int timSoDaCho, Long ngayCapNhatTimMinMax, Long ngayCapNhatLamToan, Long ngayCapNhatTimSoGiongNhau, Long ngayCapNhatTimSoDaCho, Long ngayTao) {
        this.maNguoiDung = maNguoiDung;
        this.timMinMax = timMinMax;
        this.lamToan = lamToan;
        this.timSoGiongNhau = timSoGiongNhau;
        this.timSoDaCho = timSoDaCho;
        this.ngayCapNhatTimMinMax = ngayCapNhatTimMinMax;
        this.ngayCapNhatLamToan = ngayCapNhatLamToan;
        this.ngayCapNhatTimSoGiongNhau = ngayCapNhatTimSoGiongNhau;
        this.ngayCapNhatTimSoDaCho = ngayCapNhatTimSoDaCho;
        this.ngayTao = ngayTao;
    }
}
