package com.example.numberfindinggame.model;

public class XemChat {
    private String maXemChat;
    private boolean daXem; //true là đã xem/ false chưa xem
    private int soLuongChuaXem; // số lượng tin nhắn chưa xem
    private String maPhongChat;

    private String maNguoiDung;

    private long ngayTao;

    @Override
    public String toString() {
        return "XemChat{" +
                "maXemChat='" + maXemChat + '\'' +
                ", daXem=" + daXem +
                ", soLuongChuaXem=" + soLuongChuaXem +
                ", maPhongChat='" + maPhongChat + '\'' +
                ", maNguoiDung='" + maNguoiDung + '\'' +
                ", ngayTao=" + ngayTao +
                '}';
    }

    public String getMaXemChat() {
        return maXemChat;
    }

    public void setMaXemChat(String maXemChat) {
        this.maXemChat = maXemChat;
    }

    public boolean isDaXem() {
        return daXem;
    }

    public void setDaXem(boolean daXem) {
        this.daXem = daXem;
    }

    public int getSoLuongChuaXem() {
        return soLuongChuaXem;
    }

    public void setSoLuongChuaXem(int soLuongChuaXem) {
        this.soLuongChuaXem = soLuongChuaXem;
    }

    public String getMaPhongChat() {
        return maPhongChat;
    }

    public void setMaPhongChat(String maPhongChat) {
        this.maPhongChat = maPhongChat;
    }

    public String getMaNguoiDung() {
        return maNguoiDung;
    }

    public void setMaNguoiDung(String maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
    }

    public long getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(long ngayTao) {
        this.ngayTao = ngayTao;
    }

    public XemChat(String maXemChat, boolean daXem, int soLuongChuaXem, String maPhongChat, String maNguoiDung, long ngayTao) {
        this.maXemChat = maXemChat;
        this.daXem = daXem;
        this.soLuongChuaXem = soLuongChuaXem;
        this.maPhongChat = maPhongChat;
        this.maNguoiDung = maNguoiDung;
        this.ngayTao = ngayTao;
    }

    public XemChat() {
    }
}
