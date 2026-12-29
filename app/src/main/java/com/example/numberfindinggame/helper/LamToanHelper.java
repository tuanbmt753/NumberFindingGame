
package com.example.numberfindinggame.helper;

import com.example.numberfindinggame.model.LamToan;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LamToanHelper {

    public int soLuongPhepTinh;
    public int soLuongToanHang;
    public int maxSo;
    public int manChoi;

    private final Random random = new Random();

    public LamToanHelper() {
    }

    // Cấu hình độ khó
    public void cauHinhPhepTinh(int manChoi) {

        this.manChoi = Math.max(1, Math.min(200, manChoi));

        // Số câu hỏi: cứ 10 màn tăng 1 câu
        soLuongPhepTinh = 1 + (this.manChoi - 1) / 10;

        // Số toán hạng
        if (this.manChoi <= 20) {
            soLuongToanHang = 2;
        } else if (this.manChoi <= 80) {
            soLuongToanHang = 3;
        } else if (this.manChoi <= 140) {
            soLuongToanHang = 4;
        } else if (this.manChoi <= 185) {
            soLuongToanHang = 5;
        } else {
            soLuongToanHang = 6;
        }

        // Phạm vi số
        if (this.manChoi <= 10) {
            maxSo = 9;
        } else if (this.manChoi <= 40) {
            maxSo = 12;
        } else if (this.manChoi <= 50) {
            maxSo = 15;
        } else if (this.manChoi <= 65) {
            maxSo = 20;
        } else if (this.manChoi <= 80) {
            maxSo = 25;
        } else if (this.manChoi <= 95) {
            maxSo = 25;
        } else if (this.manChoi <= 110) {
            maxSo = 30;
        } else if (this.manChoi <= 125) {
            maxSo = 40;
        } else if (this.manChoi <= 155) {
            maxSo = 50;
        } else if (this.manChoi <= 170) {
            maxSo = 60;
        } else if (this.manChoi <= 185) {
            maxSo = 80;
        } else {
            maxSo = 99;
        }
    }

    // Tạo danh sách phép tính
    public void taoPhepTinhNgauNhien(
            List<LamToan> lamToanList) {

        lamToanList.clear();

        for (int i = 0; i < soLuongPhepTinh; i++) {

            String bieuThuc = null;
            long ketQua = 0;

            // Thử tạo biểu thức hợp lệ
            for (int lanThu = 0; lanThu < 100; lanThu++) {

                StringBuilder sb = new StringBuilder();

                List<Long> dsSo = new ArrayList<>();
                List<String> dsPhep = new ArrayList<>();

                // Tạo số đầu tiên
                long soDau = random.nextInt(maxSo) + 1;

                dsSo.add(soDau);
                sb.append(soDau);

                // Tạo các số và phép toán tiếp theo
                for (int j = 1; j < soLuongToanHang; j++) {

                    String phep = taoPhepToanNgauNhien();

                    long so = random.nextInt(maxSo) + 1;

                    dsPhep.add(phep);
                    dsSo.add(so);

                    sb.append(" ")
                            .append(phep)
                            .append(" ")
                            .append(so);
                }

                // Tính kết quả theo ưu tiên toán học
                Long ketQuaTinh = tinhKetQua(dsSo, dsPhep);

                if (ketQuaTinh != null) {

                    bieuThuc = sb.toString();
                    ketQua = ketQuaTinh;

                    break;
                }
            }

            // Nếu không tạo được biểu thức hợp lệ
            // thì sử dụng phép cộng và trừ
            if (bieuThuc == null) {

                StringBuilder sb = new StringBuilder();

                ketQua = 0;

                for (int j = 0; j < soLuongToanHang; j++) {

                    long so = random.nextInt(maxSo) + 1;

                    if (j == 0) {

                        sb.append(so);
                        ketQua = so;

                    } else {

                        String phep = random.nextBoolean()
                                ? "+"
                                : "-";

                        sb.append(" ")
                                .append(phep)
                                .append(" ")
                                .append(so);

                        if (phep.equals("+")) {
                            ketQua += so;
                        } else {
                            ketQua -= so;
                        }
                    }
                }

                bieuThuc = sb.toString();
            }

            bieuThuc += " =";

            lamToanList.add(
                    new LamToan(
                            bieuThuc,
                            "?",
                            String.valueOf(ketQua)
                    )
            );
        }
    }

    // Chọn phép toán ngẫu nhiên
    private String taoPhepToanNgauNhien() {

        int ngauNhien = random.nextInt(100);

        if (manChoi <= 5) {
            return ngauNhien < 50 ? "+" : "-";
        }

        if (manChoi <= 20) {
            return ngauNhien < 40 ? "+"
                    : ngauNhien < 80 ? "-"
                    : "*";
        }

        if (manChoi <= 40) {
            return ngauNhien < 40 ? "+"
                    : ngauNhien < 75 ? "-"
                    : "*";
        }

        if (manChoi <= 80) {
            return ngauNhien < 30 ? "+"
                    : ngauNhien < 60 ? "-"
                    : ngauNhien < 85 ? "*"
                    : "/";
        }

        return ngauNhien < 25 ? "+"
                : ngauNhien < 50 ? "-"
                : ngauNhien < 80 ? "*"
                : "/";
    }

    // Tính kết quả theo ưu tiên nhân chia trước cộng trừ
    private Long tinhKetQua(
            List<Long> dsSo,
            List<String> dsPhep) {

        if (dsSo == null || dsSo.isEmpty()) {
            return null;
        }

        long tong = 0;
        long hang = dsSo.get(0);

        String phepCongTru = "+";

        for (int i = 0; i < dsPhep.size(); i++) {

            String phep = dsPhep.get(i);
            long so = dsSo.get(i + 1);

            try {

                switch (phep) {

                    case "*":
                        hang = Math.multiplyExact(hang, so);
                        break;

                    case "/":

                        // Phải chia hết
                        if (so == 0 || hang % so != 0) {
                            return null;
                        }

                        hang /= so;
                        break;

                    case "+":

                    case "-":

                        // Hoàn thành nhóm nhân chia trước
                        if (phepCongTru.equals("+")) {
                            tong = Math.addExact(tong, hang);
                        } else {
                            tong = Math.subtractExact(tong, hang);
                        }

                        hang = so;
                        phepCongTru = phep;

                        break;
                }

            } catch (ArithmeticException e) {
                return null;
            }
        }

        // Cộng nhóm cuối cùng
        try {

            if (phepCongTru.equals("+")) {
                tong = Math.addExact(tong, hang);
            } else {
                tong = Math.subtractExact(tong, hang);
            }

        } catch (ArithmeticException e) {
            return null;
        }

        return tong;
    }
}
