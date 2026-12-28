
package com.example.numberfindinggame.repository;

import androidx.annotation.NonNull;

import com.example.numberfindinggame.firebase.FirebaseManager;
import com.example.numberfindinggame.model.ThanhVienPhongChat;
import com.example.numberfindinggame.model.XemChat;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;
import java.util.Map;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class XemChatRepository {

    public interface OnXemChatListener {
        void onSuccess();

        void onFailure(String loi);
    }

    /**
     * Thêm hoặc cập nhật số lượng tin nhắn chưa xem
     *
     * @param maPhongChat         Mã phòng chat
     * @param maNguoiDungDangNhap Mã người đang đăng nhập
     */
    public void themHoacCapNhatXemChat(
            String maPhongChat,
            String maNguoiDungDangNhap,
            OnXemChatListener listener
    ) {

        if (maPhongChat == null || maPhongChat.isEmpty()
                || maNguoiDungDangNhap == null
                || maNguoiDungDangNhap.isEmpty()) {

            if (listener != null) {
                listener.onFailure("Thông tin phòng chat không hợp lệ!");
            }
            return;
        }

        DatabaseReference tvRef =
                FirebaseManager.thanhVienPhongChat();

        DatabaseReference xemChatRef =
                FirebaseManager.xemChat();

        // Bước 1: Lấy danh sách thành viên phòng chat
        tvRef.orderByChild("maPhongChat")
                .equalTo(maPhongChat)
                .addListenerForSingleValueEvent(
                        new ValueEventListener() {

                            @Override
                            public void onDataChange(
                                    @NonNull DataSnapshot snapshot) {

                                Map<String, XemChat> danhSachCapNhat =
                                        new HashMap<>();

                                long thoiGianHienTai =
                                        System.currentTimeMillis();

                                // Bước 2: Duyệt thành viên phòng chat
                                for (DataSnapshot child : snapshot.getChildren()) {

                                    ThanhVienPhongChat thanhVien =
                                            child.getValue(ThanhVienPhongChat.class);

                                    if (thanhVien == null) continue;

                                    String maNguoiDung =
                                            thanhVien.getMaNguoiDung();

                                    if (maNguoiDung == null
                                            || maNguoiDung.isEmpty()) {
                                        continue;
                                    }

                                    // Không thêm người đang đăng nhập
                                    if (maNguoiDung.equals(maNguoiDungDangNhap)) {
                                        continue;
                                    }

                                    // Tạo dữ liệu mới tạm thời
                                    danhSachCapNhat.put(
                                            maNguoiDung,
                                            new XemChat(
                                                    null,
                                                    false,
                                                    1,
                                                    maPhongChat,
                                                    maNguoiDung,
                                                    thoiGianHienTai
                                            )
                                    );
                                }

                                if (danhSachCapNhat.isEmpty()) {
                                    if (listener != null) {
                                        listener.onSuccess();
                                    }
                                    return;
                                }

                                // Bước 3: Lấy dữ liệu xem chat hiện tại
                                xemChatRef.orderByChild("maPhongChat")
                                        .equalTo(maPhongChat)
                                        .addListenerForSingleValueEvent(
                                                new ValueEventListener() {

                                                    @Override
                                                    public void onDataChange(
                                                            @NonNull DataSnapshot xemSnapshot) {

                                                        Map<String, String> maXemChatMap =
                                                                new HashMap<>();

                                                        Map<String, Integer> soLuongMap =
                                                                new HashMap<>();

                                                        // Đọc dữ liệu đã tồn tại
                                                        for (DataSnapshot child :
                                                                xemSnapshot.getChildren()) {

                                                            XemChat xemChat =
                                                                    child.getValue(XemChat.class);

                                                            if (xemChat == null) continue;

                                                            String maNguoiDung =
                                                                    xemChat.getMaNguoiDung();

                                                            if (maNguoiDung == null) continue;

                                                            maXemChatMap.put(
                                                                    maNguoiDung,
                                                                    child.getKey()
                                                            );

                                                            soLuongMap.put(
                                                                    maNguoiDung,
                                                                    xemChat.getSoLuongChuaXem()
                                                            );
                                                        }

                                                        Map<String, Object> updates =
                                                                new HashMap<>();

                                                        for (Map.Entry<String, XemChat> entry :
                                                                danhSachCapNhat.entrySet()) {

                                                            String maNguoiDung = entry.getKey();

                                                            String maXemChat =
                                                                    maXemChatMap.get(maNguoiDung);

                                                            int soLuong = 1;

                                                            if (maXemChat != null) {

                                                                // Đã tồn tại: tăng số lượng lên 1
                                                                soLuong = soLuongMap.getOrDefault(
                                                                        maNguoiDung, 0
                                                                ) + 1;

                                                            } else {

                                                                // Chưa tồn tại: tạo mã mới
                                                                maXemChat =
                                                                        xemChatRef.push().getKey();
                                                            }

                                                            if (maXemChat == null) continue;

                                                            XemChat xemChat = new XemChat(
                                                                    maXemChat,
                                                                    false,
                                                                    soLuong,
                                                                    maPhongChat,
                                                                    maNguoiDung,
                                                                    thoiGianHienTai
                                                            );

                                                            updates.put(maXemChat, xemChat);
                                                        }

                                                        // Bước 4: Ghi dữ liệu lên Firebase
                                                        xemChatRef.updateChildren(
                                                                updates,
                                                                (error, ref) -> {

                                                                    if (listener == null) return;

                                                                    if (error == null) {
                                                                        listener.onSuccess();
                                                                    } else {
                                                                        listener.onFailure(
                                                                                error.getMessage()
                                                                        );
                                                                    }
                                                                });
                                                    }

                                                    @Override
                                                    public void onCancelled(
                                                            @NonNull DatabaseError error) {

                                                        if (listener != null) {
                                                            listener.onFailure(
                                                                    error.getMessage()
                                                            );
                                                        }
                                                    }
                                                });
                            }

                            @Override
                            public void onCancelled(
                                    @NonNull DatabaseError error) {

                                if (listener != null) {
                                    listener.onFailure(error.getMessage());
                                }
                            }
                        });
    }

    public void xoaXemChat(
            String maNguoiDung,
            String maPhongChat,
            OnXemChatListener listener
    ) {

        if (maNguoiDung == null || maNguoiDung.isEmpty()
                || maPhongChat == null || maPhongChat.isEmpty()) {

            if (listener != null) {
                listener.onFailure("Thông tin không hợp lệ!");
            }
            return;
        }

        FirebaseManager.xemChat()
                .orderByChild("maPhongChat")
                .equalTo(maPhongChat)
                .addListenerForSingleValueEvent(
                        new ValueEventListener() {

                            @Override
                            public void onDataChange(
                                    @NonNull DataSnapshot snapshot) {

                                boolean timThay = false;

                                for (DataSnapshot child : snapshot.getChildren()) {

                                    XemChat xemChat =
                                            child.getValue(XemChat.class);

                                    if (xemChat == null) continue;

                                    if (maNguoiDung.equals(
                                            xemChat.getMaNguoiDung())) {

                                        timThay = true;

                                        child.getRef().removeValue(
                                                (error, ref) -> {

                                                    if (listener == null) return;

                                                    if (error == null) {
                                                        listener.onSuccess();
                                                    } else {
                                                        listener.onFailure(
                                                                error.getMessage()
                                                        );
                                                    }
                                                });

                                        return;
                                    }
                                }

                                if (!timThay && listener != null) {
                                    listener.onSuccess();
                                }
                            }

                            @Override
                            public void onCancelled(
                                    @NonNull DatabaseError error) {

                                if (listener != null) {
                                    listener.onFailure(error.getMessage());
                                }
                            }
                        });
    }

    public interface OnSoLuongChuaXemListener {
        void onSuccess(int soLuong);

        void onFailure(String loi);
    }

    public void laySoLuongTinNhanChuaXem(
            String maPhongChat,
            String maNguoiDungDangNhap,
            OnSoLuongChuaXemListener listener
    ) {

        if (maPhongChat == null || maPhongChat.isEmpty()
                || maNguoiDungDangNhap == null
                || maNguoiDungDangNhap.isEmpty()) {

            if (listener != null) {
                listener.onSuccess(0);
            }
            return;
        }

        FirebaseManager.xemChat()
                .orderByChild("maPhongChat")
                .equalTo(maPhongChat)
                .addListenerForSingleValueEvent(
                        new ValueEventListener() {

                            @Override
                            public void onDataChange(
                                    @NonNull DataSnapshot snapshot) {

                                int soLuongChuaXem = 0;

                                for (DataSnapshot child :
                                        snapshot.getChildren()) {

                                    XemChat xemChat =
                                            child.getValue(XemChat.class);

                                    if (xemChat == null) continue;

                                    if (maNguoiDungDangNhap.equals(
                                            xemChat.getMaNguoiDung())) {

                                        if (!xemChat.isDaXem()) {
                                            soLuongChuaXem = Math.max(
                                                    0,
                                                    xemChat.getSoLuongChuaXem()
                                            );
                                        }

                                        break;
                                    }
                                }

                                if (listener != null) {
                                    listener.onSuccess(soLuongChuaXem);
                                }
                            }

                            @Override
                            public void onCancelled(
                                    @NonNull DatabaseError error) {

                                if (listener != null) {
                                    listener.onFailure(error.getMessage());
                                }
                            }
                        });
    }

    public interface OnTongSoTinNhanChuaXemListener {
        void onSuccess(int tongSoLuong);

        void onFailure(String loi);
    }

    public void layTongSoTinNhanChuaXem(
            String maNguoiDung,
            OnTongSoTinNhanChuaXemListener listener
    ) {

        if (maNguoiDung == null || maNguoiDung.trim().isEmpty()) {
            if (listener != null) {
                listener.onSuccess(0);
            }
            return;
        }

        // Lấy danh sách phòng chat mà người dùng tham gia
        FirebaseManager.thanhVienPhongChat()
                .orderByChild("maNguoiDung")
                .equalTo(maNguoiDung)
                .addListenerForSingleValueEvent(
                        new ValueEventListener() {

                            @Override
                            public void onDataChange(
                                    @NonNull DataSnapshot snapshot
                            ) {

                                // Lưu danh sách mã phòng chat không trùng
                                Set<String> danhSachMaPhongChat = new HashSet<>();

                                for (DataSnapshot child : snapshot.getChildren()) {

                                    ThanhVienPhongChat thanhVien =
                                            child.getValue(ThanhVienPhongChat.class);

                                    if (thanhVien == null) continue;

                                    String maPhongChat =
                                            thanhVien.getMaPhongChat();

                                    if (maPhongChat != null
                                            && !maPhongChat.trim().isEmpty()) {

                                        danhSachMaPhongChat.add(maPhongChat);
                                    }
                                }

                                // Không tham gia phòng chat nào
                                if (danhSachMaPhongChat.isEmpty()) {
                                    if (listener != null) {
                                        listener.onSuccess(0);
                                    }
                                    return;
                                }

                                AtomicInteger tongSoLuong =
                                        new AtomicInteger(0);

                                AtomicInteger soPhongDaXuLy =
                                        new AtomicInteger(0);

                                AtomicBoolean daKetThuc =
                                        new AtomicBoolean(false);

                                int tongSoPhong = danhSachMaPhongChat.size();

                                // Lấy số tin nhắn chưa xem của từng phòng
                                for (String maPhongChat : danhSachMaPhongChat) {

                                    laySoLuongTinNhanChuaXem(
                                            maPhongChat,
                                            maNguoiDung,
                                            new OnSoLuongChuaXemListener() {

                                                @Override
                                                public void onSuccess(int soLuong) {

                                                    tongSoLuong.addAndGet(
                                                            Math.max(0, soLuong)
                                                    );

                                                    // Đếm số phòng đã xử lý
                                                    if (soPhongDaXuLy.incrementAndGet()
                                                            == tongSoPhong) {

                                                        if (listener != null
                                                                && daKetThuc.compareAndSet(
                                                                false, true)) {

                                                            listener.onSuccess(
                                                                    tongSoLuong.get()
                                                            );
                                                        }
                                                    }
                                                }

                                                @Override
                                                public void onFailure(String loi) {

                                                    if (listener != null
                                                            && daKetThuc.compareAndSet(
                                                            false, true)) {

                                                        listener.onFailure(loi);
                                                    }
                                                }
                                            }
                                    );
                                }
                            }

                            @Override
                            public void onCancelled(
                                    @NonNull DatabaseError error
                            ) {

                                if (listener != null) {
                                    listener.onFailure(error.getMessage());
                                }
                            }
                        }
                );
    }
}
