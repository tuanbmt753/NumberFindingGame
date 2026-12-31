package com.example.numberfindinggame.activity.bangxephang;

import static com.example.numberfindinggame.helper.HinhAnhHelper.chuyenByteSangBitMap;
import static com.example.numberfindinggame.helper.HinhAnhHelper.chuyenStringSangByte;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.adapter.bangxephang.BangXepHangAdapter;
import com.example.numberfindinggame.adapter.bangxephang.ChonXemXepHangAdapter;
import com.example.numberfindinggame.constant.ActivityType;
import com.example.numberfindinggame.constant.DanhSachChonKieuChoi;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.constant.LoaiKieuChoi;
import com.example.numberfindinggame.helper.GlitchView;
import com.example.numberfindinggame.helper.HieuUngGlitchLayout;
import com.example.numberfindinggame.helper.MessageHelper;
import com.example.numberfindinggame.helper.NetworkHelper;
import com.example.numberfindinggame.manager.HieuUngLogoManager;
import com.example.numberfindinggame.manager.MenuManager;
import com.example.numberfindinggame.manager.MusicManager;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.ChonKieuChoi;
import com.example.numberfindinggame.model.KieuChoi;
import com.example.numberfindinggame.model.NguoiDung;
import com.example.numberfindinggame.model.TimSo;
import com.example.numberfindinggame.repository.KieuChoiRepository;
import com.example.numberfindinggame.repository.NguoiDungRepository;
import com.example.numberfindinggame.session.NhacHieuUngNenSession;
import com.example.numberfindinggame.session.SessionManager;
import com.example.numberfindinggame.utils.LoadingDialog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BangXepHangActivity extends AppCompatActivity {
    private NguoiDungRepository nguoiDungRepository = new NguoiDungRepository();
    private String maNguoiDung;
    private MenuManager menuManager;
    private RecyclerView recyclerBangXepHang;

    BangXepHangAdapter bangXepHangAdapter;
    private ArrayList<KieuChoi> kieuChoiArrayList = new ArrayList<>();
    private KieuChoiRepository kieuChoiRepository = new KieuChoiRepository();
    private String loaiKieuChoi = LoaiKieuChoi.TIM_MIN_MAX;

    private TextView tvHangChoi, tvTienTrinh,tvTenBangXepHang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bang_xep_hang);

        menuManager = new MenuManager(this, ActivityType.CHON_XEM_BANG_XEP_HANG);

        setControl();
        setEvent();

    }

    private void setEvent() {

        if (getIntent().hasExtra(IntentKey.LOAI_KIEU_CHOI)) {
            loaiKieuChoi = getIntent().getStringExtra(IntentKey.LOAI_KIEU_CHOI);
        }


        MusicManager.play(this);
        //Khởi tạo nhạc hiệu ứng 1 lần
        SoundManager.init(this);
        maNguoiDung = SessionManager.getUserId(BangXepHangActivity.this);

        layDanhSachKieuChoi();

    }

    private void khoiTao() {
        sapXepKieuChoi();
        layHangNguoiChoi();
        bangXepHangAdapter = new BangXepHangAdapter(this, kieuChoiArrayList, loaiKieuChoi);
        recyclerBangXepHang.setLayoutManager(new GridLayoutManager(this, 1));
        recyclerBangXepHang.setAdapter(bangXepHangAdapter);

    }

    private void layDanhSachKieuChoi() {
        kieuChoiRepository.layDanhSachKieuChoi(
                new KieuChoiRepository.OnGetDanhSachKieuChoiListener() {

                    @Override
                    public void onSuccess(List<KieuChoi> danhSach) {

                        if (danhSach.isEmpty()) {
                            return;
                        }


                        for (KieuChoi item : danhSach) {

                            Log.d("BANG_XEP_HANG",
                                    "Người dùng: " + item.getMaNguoiDung());

                            Log.d("BANG_XEP_HANG",
                                    "Tiến trình tìm số: " + item.getTimMinMax());

                            Log.d("BANG_XEP_HANG",
                                    "Tiến trình làm toán: " + item.getLamToan());
                            kieuChoiArrayList.add(item);
                        }
                        khoiTao();
                    }

                    @Override
                    public void onFailure(String loi) {
                        Log.e("BANG_XEP_HANG", loi);
                    }
                }
        );
    }

    private void setControl() {
        recyclerBangXepHang = findViewById(R.id.recyclerBangXepHang);

        tvHangChoi = findViewById(R.id.tvHangChoi);
        tvTienTrinh = findViewById(R.id.tvTienTrinh);
        tvTenBangXepHang = findViewById(R.id.tvTenBangXepHang);
    }

    private void layThongTinNguoiDung(String maNguoiDung) {
        if (!NetworkHelper.isConnected(BangXepHangActivity.this)) {

            MessageHelper.error(
                    BangXepHangActivity.this,
                    "Không có kết nối Internet"
            );

            return;
        }

        LoadingDialog loading =
                new LoadingDialog(BangXepHangActivity.this);
        loading.setMessage("Đang lấy thông tin người dùng...");
        loading.show();

        nguoiDungRepository.layNguoiDungTheoMa(
                maNguoiDung,
                task -> {

                    if (task.isSuccessful() && task.getResult().exists()) {
                        NguoiDung nguoiDung = task.getResult().getValue(NguoiDung.class);

                        loading.dismiss();


                    }
                }
        );
    }

    private void sapXepKieuChoi() {

        if (kieuChoiArrayList == null || kieuChoiArrayList.isEmpty()) {
            return;
        }

        // Xóa những người chơi có tiến trình bằng 0
        kieuChoiArrayList.removeIf(kieuChoi ->
                layTienTrinh(kieuChoi) == 0
        );

        // Sắp xếp tiến trình giảm dần, ngày tăng dần
        Collections.sort(kieuChoiArrayList, (a, b) -> {

            // 1. So sánh tiến trình
            int tienTrinhA = layTienTrinh(a);
            int tienTrinhB = layTienTrinh(b);

            int soSanhTienTrinh = Integer.compare(
                    tienTrinhB,
                    tienTrinhA
            );

            if (soSanhTienTrinh != 0) {
                return soSanhTienTrinh;
            }

            // 2. Nếu tiến trình bằng nhau thì so sánh ngày
            Long ngayA = layNgayCapNhat(a);
            Long ngayB = layNgayCapNhat(b);

            // Ngày cũ đứng trước
            if (ngayA == null) ngayA = Long.MAX_VALUE;
            if (ngayB == null) ngayB = Long.MAX_VALUE;

            return Long.compare(ngayA, ngayB);
        });
    }

    private int layTienTrinh(KieuChoi kieuChoi) {

        switch (loaiKieuChoi) {

            case LoaiKieuChoi.TIM_MIN_MAX:
                return kieuChoi.getTimMinMax();

            case LoaiKieuChoi.LAM_TOAN:
                return kieuChoi.getLamToan();

            case LoaiKieuChoi.TIM_SO_GIONG_NHAU:
                return kieuChoi.getTimSoGiongNhau();

            case LoaiKieuChoi.TIM_SO_DA_CHO:
                return kieuChoi.getTimSoDaCho();

            default:
                return 0;
        }
    }


    private Long layNgayCapNhat(KieuChoi kieuChoi) {

        switch (loaiKieuChoi) {

            case LoaiKieuChoi.TIM_MIN_MAX:
                return kieuChoi.getNgayCapNhatTimMinMax();

            case LoaiKieuChoi.LAM_TOAN:
                return kieuChoi.getNgayCapNhatLamToan();

            case LoaiKieuChoi.TIM_SO_GIONG_NHAU:
                return kieuChoi.getNgayCapNhatTimSoGiongNhau();

            case LoaiKieuChoi.TIM_SO_DA_CHO:
                return kieuChoi.getNgayCapNhatTimSoDaCho();

            default:
                return null;
        }
    }

    private void layHangNguoiChoi() {
        tvHangChoi.setText("Hạng chơi: Vô hạng");
        tvTienTrinh.setText("Tiến trình: 0");

        for (int i = 0; i < kieuChoiArrayList.size(); i++) {
            KieuChoi kieuChoi = kieuChoiArrayList.get(i);
            if (maNguoiDung.equals(kieuChoi.getMaNguoiDung())) {

                if (loaiKieuChoi.equals(LoaiKieuChoi.TIM_MIN_MAX)) {

                    tvHangChoi.setText("Hạng chơi: " + (i + 1));
                    tvTienTrinh.setText("Tiến trình: " + kieuChoi.getTimMinMax());
                    tvTenBangXepHang.setText("Bảng xếp hạng tìm min or max");

                } else if (loaiKieuChoi.equals(LoaiKieuChoi.LAM_TOAN)) {

                    tvHangChoi.setText("Hạng chơi: " + (i + 1));
                    tvTienTrinh.setText("Tiến trình: " + kieuChoi.getLamToan());
                    tvTenBangXepHang.setText("Bảng xếp hạng làm toán");

                } else if (loaiKieuChoi.equals(LoaiKieuChoi.TIM_SO_GIONG_NHAU)) {

                    tvHangChoi.setText("Hạng chơi: " + (i + 1));
                    tvTienTrinh.setText("Tiến trình: " + kieuChoi.getTimSoGiongNhau());
                    tvTenBangXepHang.setText("Bảng xếp hạng tìm số giống nhau");

                } else if (loaiKieuChoi.equals(LoaiKieuChoi.TIM_SO_DA_CHO)) {

                    tvHangChoi.setText("Hạng chơi: " + (i + 1));
                    tvTienTrinh.setText("Tiến trình: " + kieuChoi.getTimSoDaCho());
                    tvTenBangXepHang.setText("Bảng xếp hạng tìm số đã cho");

                }


            }
        }
    }

}