package com.example.numberfindinggame.helper;

import com.example.numberfindinggame.model.LamToan;

import java.util.List;
import java.util.Random;

public class LamToanHelper {
    public static void taoPhepTinhNgauNhienKetQuaTuMotDenChin(Integer soLuongPhepTinh, List<LamToan> lamToanList) {
        lamToanList.clear();

        Random random = new Random();

        String[] phepTinh = {"+", "-", "*", "/"};

        for (int i = 0; i < soLuongPhepTinh; i++) {

            int so1, so2, ketQua;
            String phep;

            while (true) {

                phep = phepTinh[random.nextInt(phepTinh.length)];

                so1 = random.nextInt(9) + 1;
                so2 = random.nextInt(9) + 1;

                switch (phep) {

                    case "+":
                        ketQua = so1 + so2;
                        break;

                    case "-":
                        ketQua = so1 - so2;
                        break;

                    case "*":
                        ketQua = so1 * so2;
                        break;

                    case "/":
                        if (so1 % so2 != 0) {
                            continue;
                        }

                        ketQua = so1 / so2;
                        break;

                    default:
                        continue;
                }

                // Giới hạn kết quả từ 1 đến 9
                if (ketQua >= 1 && ketQua <= 9) {
                    break;
                }
            }

            String noiDung = so1 + " " + phep + " " + so2 + " =";

            lamToanList.add(
                    new LamToan(noiDung, "?", String.valueOf(ketQua))
            );
        }
    }


    public static void taoPhepTinhNgauNhienLonHonKhong(Integer soLuongPhepTinh, List<LamToan> lamToanList) {
        lamToanList.clear();

        Random random = new Random();

        String[] phepTinh = {"+", "-", "*", "/"};

        for (int i = 0; i < soLuongPhepTinh; i++) {

            int so1, so2, ketQua;
            String phep;

            while (true) {

                phep = phepTinh[random.nextInt(phepTinh.length)];

                so1 = random.nextInt(10) + 1;
                so2 = random.nextInt(10) + 1;

                switch (phep) {

                    case "+":
                        ketQua = so1 + so2;
                        break;

                    case "-":
                        ketQua = so1 - so2;
                        break;

                    case "*":
                        ketQua = so1 * so2;
                        break;

                    case "/":
                        if (so1 % so2 != 0) {
                            continue;
                        }

                        ketQua = so1 / so2;
                        break;

                    default:
                        continue;
                }

                // Giới hạn kết quả từ 1 đến 9
                if (ketQua >= 0 ) {
                    break;
                }
            }

            String noiDung = so1 + " " + phep + " " + so2 + " =";

            lamToanList.add(
                    new LamToan(noiDung, "?", String.valueOf(ketQua))
            );
        }
    }
}
