package com.example.numberfindinggame.model;

public class KieuChoi {
    private String maNguoiDung;
    private int timMinMax;
    private int lamToan;
    private int timSoGiongNhau;
    private Long ngayCapNhat;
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
                ", ngayCapNhat=" + ngayCapNhat +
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

    public KieuChoi(String maNguoiDung, int timMinMax, int lamToan, int timSoGiongNhau, Long ngayCapNhat, Long ngayTao) {
        this.maNguoiDung = maNguoiDung;
        this.timMinMax = timMinMax;
        this.lamToan = lamToan;
        this.timSoGiongNhau = timSoGiongNhau;
        this.ngayCapNhat = ngayCapNhat;
        this.ngayTao = ngayTao;
    }
}
