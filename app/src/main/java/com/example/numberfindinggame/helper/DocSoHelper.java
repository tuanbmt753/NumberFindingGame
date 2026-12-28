package com.example.numberfindinggame.helper;

public class DocSoHelper {
    public static String docSo(int so) {
        if (so == 0) return "không";
        if (so < 0) return "âm " + docSo(-so);

        String[] donVi = {
                "không", "một", "hai", "ba", "bốn",
                "năm", "sáu", "bảy", "tám", "chín"
        };

        if (so < 10) {
            return donVi[so];
        }

        if (so < 20) {
            if (so == 10) return "mười";
            if (so == 15) return "mười lăm";

            return "mười " + donVi[so % 10];
        }

        if (so < 100) {
            int hangChuc = so / 10;
            int hangDonVi = so % 10;

            String ketQua = donVi[hangChuc] + " mươi";

            if (hangDonVi == 1) {
                ketQua += " mốt";
            } else if (hangDonVi == 5) {
                ketQua += " lăm";
            } else if (hangDonVi != 0) {
                ketQua += " " + donVi[hangDonVi];
            }

            return ketQua;
        }

        if (so < 1000) {
            int hangTram = so / 100;
            int phanDu = so % 100;

            String ketQua = donVi[hangTram] + " trăm";

            if (phanDu == 0) return ketQua;

            if (phanDu < 10) {
                return ketQua + " lẻ " + docSo(phanDu);
            }

            return ketQua + " " + docSo(phanDu);
        }

        return String.valueOf(so);
    }
}
