
package com.example.numberfindinggame.repository;

import com.example.numberfindinggame.constant.LoaiKieuChoi;
import com.example.numberfindinggame.firebase.FirebaseManager;
import com.example.numberfindinggame.model.KieuChoi;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KieuChoiRepository {

    public interface OnKieuChoiListener {
        void onSuccess();

        void onFailure(String loi);
    }


    public void luuKieuChoi(
            String maNguoiDung,
            String loaiKieuChoi,
            int manChoi,
            OnKieuChoiListener listener
    ) {

        if (maNguoiDung == null || maNguoiDung.trim().isEmpty()) {
            listener.onFailure("Mã người dùng không hợp lệ");
            return;
        }

        if (manChoi < 0) {
            listener.onFailure("Màn chơi không hợp lệ");
            return;
        }

        String tenTruong;
        String tenTruongNgayCapNhat;

        switch (loaiKieuChoi) {

            case LoaiKieuChoi.TIM_MIN_MAX:
                tenTruong = "timMinMax";
                tenTruongNgayCapNhat = "ngayCapNhatTimMinMax";
                break;

            case LoaiKieuChoi.LAM_TOAN:
                tenTruong = "lamToan";
                tenTruongNgayCapNhat = "ngayCapNhatLamToan";
                break;

            case LoaiKieuChoi.TIM_SO_GIONG_NHAU:
                tenTruong = "timSoGiongNhau";
                tenTruongNgayCapNhat = "ngayCapNhatTimSoGiongNhau";
                break;

            case LoaiKieuChoi.TIM_SO_DA_CHO:
                tenTruong = "timSoDaCho";
                tenTruongNgayCapNhat = "ngayCapNhatTimSoDaCho";
                break;

            default:
                listener.onFailure("Loại kiểu chơi không hợp lệ");
                return;
        }

        DatabaseReference ref = FirebaseManager.kieuChoi()
                .child(maNguoiDung);

        ref.addListenerForSingleValueEvent(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot snapshot) {

                Integer manChoiCu = snapshot.child(tenTruong)
                        .getValue(Integer.class);

                // Không cập nhật nếu màn mới không cao hơn màn cũ
                if (manChoiCu != null && manChoi <= manChoiCu) {
                    listener.onSuccess();
                    return;
                }

                long thoiGian = System.currentTimeMillis();

                Map<String, Object> duLieu = new HashMap<>();

                duLieu.put("maNguoiDung", maNguoiDung);
                duLieu.put(tenTruong, manChoi);

                // Cập nhật ngày riêng của loại chơi
                duLieu.put(tenTruongNgayCapNhat, thoiGian);

                // Chỉ thêm ngày tạo khi người dùng chưa có dữ liệu
                if (!snapshot.exists()) {
                    duLieu.put("ngayTao", thoiGian);
                }

                ref.updateChildren(duLieu)
                        .addOnSuccessListener(unused ->
                                listener.onSuccess()
                        )
                        .addOnFailureListener(e ->
                                listener.onFailure(e.getMessage())
                        );
            }

            @Override
            public void onCancelled(DatabaseError error) {
                listener.onFailure(error.getMessage());
            }
        });
    }


    public void xoaKieuChoi(
            String maNguoiDung,
            OnKieuChoiListener listener
    ) {

        if (maNguoiDung == null || maNguoiDung.trim().isEmpty()) {
            listener.onFailure("Mã người dùng không hợp lệ");
            return;
        }

        FirebaseManager.kieuChoi()
                .child(maNguoiDung)
                .removeValue()
                .addOnSuccessListener(unused ->
                        listener.onSuccess()
                )
                .addOnFailureListener(e ->
                        listener.onFailure(e.getMessage())
                );
    }

    public void layKieuChoi(
            String maNguoiDung,
            OnGetKieuChoiListener listener
    ) {

        if (maNguoiDung == null || maNguoiDung.trim().isEmpty()) {
            listener.onFailure("Mã người dùng không hợp lệ");
            return;
        }

        FirebaseManager.kieuChoi()
                .child(maNguoiDung)
                .addListenerForSingleValueEvent(new ValueEventListener() {

                    @Override
                    public void onDataChange(DataSnapshot snapshot) {

                        if (!snapshot.exists()) {
                            listener.onSuccess(null);
                            return;
                        }

                        KieuChoi kieuChoi = snapshot.getValue(KieuChoi.class);

                        if (kieuChoi == null) {
                            listener.onSuccess(null);
                            return;
                        }

                        listener.onSuccess(kieuChoi);
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        listener.onFailure(error.getMessage());
                    }
                });
    }

    public void layDanhSachKieuChoi(
            OnGetDanhSachKieuChoiListener listener
    ) {

        FirebaseManager.kieuChoi()
                .addListenerForSingleValueEvent(new ValueEventListener() {

                    @Override
                    public void onDataChange(DataSnapshot snapshot) {

                        List<KieuChoi> danhSach = new ArrayList<>();

                        if (!snapshot.exists()) {
                            listener.onSuccess(danhSach);
                            return;
                        }

                        for (DataSnapshot data : snapshot.getChildren()) {

                            KieuChoi kieuChoi = data.getValue(KieuChoi.class);

                            if (kieuChoi != null) {

                                // Lấy mã người dùng từ key nếu cần
                                if (kieuChoi.getMaNguoiDung() == null) {
                                    kieuChoi.setMaNguoiDung(data.getKey());
                                }

                                danhSach.add(kieuChoi);
                            }
                        }

                        listener.onSuccess(danhSach);
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        listener.onFailure(error.getMessage());
                    }
                });
    }

    public interface OnGetDanhSachKieuChoiListener {

        void onSuccess(List<KieuChoi> danhSach);

        void onFailure(String loi);
    }


    public interface OnGetKieuChoiListener {
        void onSuccess(KieuChoi kieuChoi);

        void onFailure(String loi);
    }
}
