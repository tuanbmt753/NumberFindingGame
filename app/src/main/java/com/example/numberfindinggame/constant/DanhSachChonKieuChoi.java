package com.example.numberfindinggame.constant;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.model.BackgroundItem;
import com.example.numberfindinggame.model.ChonKieuChoi;
import com.example.numberfindinggame.model.LinkHinhNenDong;

import java.util.ArrayList;

public class DanhSachChonKieuChoi {

    private ArrayList<ChonKieuChoi> dsChonKieuChois = new ArrayList<>();

    public DanhSachChonKieuChoi() {
        dsChonKieuChois.clear();
        dsChonKieuChois.add(new ChonKieuChoi(LoaiKieuChoi.TIM_MIN_MAX, "Tìm Min or Max", "Tìm tất cả số lớn nhất hoặc nhỏ nhất có trong danh sách"));
        dsChonKieuChois.add(new ChonKieuChoi(LoaiKieuChoi.LAM_TOAN, "Làm toán", "Chọn kết quả đúng cho phép tính sau"));
        dsChonKieuChois.add(new ChonKieuChoi(LoaiKieuChoi.TIM_SO_GIONG_NHAU, "Tìm số giống nhau", "Tìm tất cả cặp số giống nhau có trong danh sách"));
        dsChonKieuChois.add(new ChonKieuChoi(LoaiKieuChoi.TIM_SO_DA_CHO, "Tìm số đã cho", "Màn chơi cung cấp một số và phải tìm tất cả chúng"));
    }

    public ArrayList<ChonKieuChoi> getDsChonKieuChois() {
        return dsChonKieuChois;
    }

    public void setDsChonKieuChois(ArrayList<ChonKieuChoi> dsChonKieuChois) {
        this.dsChonKieuChois = dsChonKieuChois;
    }
}
