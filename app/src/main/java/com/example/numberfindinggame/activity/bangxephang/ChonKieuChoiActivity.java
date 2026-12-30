package com.example.numberfindinggame.activity.bangxephang;

import static com.example.numberfindinggame.helper.HinhAnhHelper.chuyenByteSangBitMap;
import static com.example.numberfindinggame.helper.HinhAnhHelper.chuyenStringSangByte;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.adapter.BangXepHangAdapter;
import com.example.numberfindinggame.adapter.ChonKieuChoiAdapter;
import com.example.numberfindinggame.constant.DanhSachChonKieuChoi;
import com.example.numberfindinggame.helper.GlitchView;
import com.example.numberfindinggame.helper.HieuUngGlitchLayout;
import com.example.numberfindinggame.helper.MessageHelper;
import com.example.numberfindinggame.helper.NetworkHelper;
import com.example.numberfindinggame.manager.HieuUngLogoManager;
import com.example.numberfindinggame.manager.MenuManager;
import com.example.numberfindinggame.manager.MusicManager;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.ChonKieuChoi;
import com.example.numberfindinggame.model.NguoiDung;
import com.example.numberfindinggame.repository.NguoiDungRepository;
import com.example.numberfindinggame.session.NhacHieuUngNenSession;
import com.example.numberfindinggame.session.SessionManager;
import com.example.numberfindinggame.utils.LoadingDialog;

import java.util.ArrayList;

public class ChonKieuChoiActivity extends AppCompatActivity {
    private NguoiDungRepository nguoiDungRepository = new NguoiDungRepository();

    private String maNguoiDung;
    private Integer manChoiHienTai = 0;

    private ImageView imgLogo;
    private HieuUngGlitchLayout layoutGlitch;
    private ConstraintLayout layoutLogo;
    private GlitchView viewNhieu;
    private NhacHieuUngNenSession nhacHieuUngNenSession;
    private MenuManager menuManager;

    private HieuUngLogoManager hieuUngLogoManager;

    private RecyclerView recyclerViewKieuChoi;

    private BangXepHangAdapter bangXepHangAdapter;
    private ArrayList<ChonKieuChoi> chonKieuChoiArrayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chon_kieu_choi);

        menuManager = new MenuManager(this);

        setControl();
        setEvent();

    }

    private void setEvent() {

        nhacHieuUngNenSession = new NhacHieuUngNenSession(this);
        MusicManager.play(this);

        //Khởi tạo nhạc hiệu ứng 1 lần
        SoundManager.init(this);

        // Khởi tạo hiệu ứng logo
        hieuUngLogoManager = new HieuUngLogoManager(
                this,
                layoutLogo,
                layoutGlitch,
                viewNhieu
        );

        hieuUngLogoManager.khoiTao();

        maNguoiDung = SessionManager.getUserId(ChonKieuChoiActivity.this);

        layThongTinNguoiDung(maNguoiDung);
        khoiTao();

    }

    private void khoiTao() {
        DanhSachChonKieuChoi danhSachChonKieuChoi = new DanhSachChonKieuChoi();
        chonKieuChoiArrayList.addAll(danhSachChonKieuChoi.getDsChonKieuChois());

        bangXepHangAdapter = new BangXepHangAdapter(this, chonKieuChoiArrayList);

        recyclerViewKieuChoi.setLayoutManager(new GridLayoutManager(this, 1));
        recyclerViewKieuChoi.setAdapter(bangXepHangAdapter);
    }

    private void setControl() {
        imgLogo = findViewById(R.id.imgLogo);

        layoutLogo = findViewById(R.id.layoutLogo);
        layoutGlitch = findViewById(R.id.layoutGlitch);

        viewNhieu = findViewById(R.id.viewNhieu);

        recyclerViewKieuChoi = findViewById(R.id.recyclerViewKieuChoi);
    }

    private void layThongTinNguoiDung(String maNguoiDung) {
        if (!NetworkHelper.isConnected(ChonKieuChoiActivity.this)) {

            MessageHelper.error(
                    ChonKieuChoiActivity.this,
                    "Không có kết nối Internet"
            );

            return;
        }

        LoadingDialog loading =
                new LoadingDialog(ChonKieuChoiActivity.this);
        loading.setMessage("Đang lấy thông tin người dùng...");
        loading.show();

        nguoiDungRepository.layNguoiDungTheoMa(
                maNguoiDung,
                task -> {

                    if (task.isSuccessful() && task.getResult().exists()) {
                        NguoiDung nguoiDung = task.getResult().getValue(NguoiDung.class);
                        try {
                            if (!nguoiDung.getHinhDaiDien().equals("")) {
                                byte[] byteArrayHinh = chuyenStringSangByte(nguoiDung.getHinhDaiDien());
                                imgLogo.setImageBitmap(chuyenByteSangBitMap(byteArrayHinh));
                            } else {
                                imgLogo.setImageResource(R.drawable.avatar_default);
                            }
                        } catch (Exception exception) {
                            imgLogo.setImageResource(R.drawable.avatar_default);
                        }


                        loading.dismiss();


                    }
                }
        );
    }

    @Override
    protected void onStart() {
        super.onStart();

        if (hieuUngLogoManager != null) {
            hieuUngLogoManager.tiepTuc();
        }
    }

    @Override
    protected void onStop() {
        if (hieuUngLogoManager != null) {
            hieuUngLogoManager.tamDung();
        }

        super.onStop();
    }

    @Override
    protected void onDestroy() {

        if (hieuUngLogoManager != null) {
            hieuUngLogoManager.dungHieuUng();
        }

        super.onDestroy();
    }
}