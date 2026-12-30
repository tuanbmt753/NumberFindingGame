package com.example.numberfindinggame.activity.manchoi.timsodacho;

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
import com.example.numberfindinggame.adapter.timsodacho.ManChoiTimSoDaChoAdapter;
import com.example.numberfindinggame.adapter.timsogiongnhau.ManChoiTimSoGiongNhauAdapter;
import com.example.numberfindinggame.constant.ActivityType;
import com.example.numberfindinggame.helper.GlitchView;
import com.example.numberfindinggame.helper.HieuUngGlitchLayout;
import com.example.numberfindinggame.helper.MessageHelper;
import com.example.numberfindinggame.helper.NetworkHelper;
import com.example.numberfindinggame.manager.HieuUngLogoManager;
import com.example.numberfindinggame.manager.MenuManager;
import com.example.numberfindinggame.manager.MusicManager;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.KieuChoi;
import com.example.numberfindinggame.model.ManChoi;
import com.example.numberfindinggame.model.NguoiDung;
import com.example.numberfindinggame.repository.KieuChoiRepository;
import com.example.numberfindinggame.repository.NguoiDungRepository;
import com.example.numberfindinggame.session.NhacHieuUngNenSession;
import com.example.numberfindinggame.session.SessionManager;
import com.example.numberfindinggame.utils.LoadingDialog;

import java.util.ArrayList;
import java.util.List;

public class ManChoiTimSoDaChoActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ManChoiTimSoDaChoAdapter adapter;
    private List<ManChoi> manChoiList;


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

    private KieuChoiRepository repository = new KieuChoiRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_man_choi);

        menuManager = new MenuManager(this, ActivityType.CHON_KIEU_CHOI);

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

        maNguoiDung = SessionManager.getUserId(ManChoiTimSoDaChoActivity.this);
        layManChoiHienTai(maNguoiDung);
        layThongTinNguoiDung(maNguoiDung);


    }

    private void khoiTao() {
        manChoiList = taoDuLieuMau(400);
        adapter = new ManChoiTimSoDaChoAdapter(this, manChoiList, manChoiHienTai);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        recyclerView.setAdapter(adapter);
        // Scroll đến màn 10 (index = 9)
        recyclerView.scrollToPosition(manChoiHienTai - 1);
    }

    private void layManChoiHienTai(String maNguoiDung) {
        if (!NetworkHelper.isConnected(ManChoiTimSoDaChoActivity.this)) {

            MessageHelper.error(
                    ManChoiTimSoDaChoActivity.this,
                    "Không có kết nối Internet"
            );
        }

        repository.layKieuChoi(
                maNguoiDung,
                new KieuChoiRepository.OnGetKieuChoiListener() {

                    @Override
                    public void onSuccess(KieuChoi kieuChoi) {

                        if (kieuChoi == null) {
                            // Người dùng chưa có dữ liệu kiểu chơi
                            manChoiHienTai = 0;

                            // Xử lý dữ liệu
                            khoiTao();
                            return;
                        }

                        int manTimMinMax = kieuChoi.getTimMinMax();
                        int manLamToan = kieuChoi.getLamToan();
                        int timSoGiongNhau = kieuChoi.getTimSoGiongNhau();
                        int timSoDaCho = kieuChoi.getTimSoDaCho();

                        manChoiHienTai = timSoDaCho;

                        // Xử lý dữ liệu
                        khoiTao();
                    }

                    @Override
                    public void onFailure(String loi) {
                        // Xử lý lỗi
                        MessageHelper.error(ManChoiTimSoDaChoActivity.this, loi);
                    }
                }
        );
    }


    private List<ManChoi> taoDuLieuMau(int soMan) {
        List<ManChoi> list = new ArrayList<>();
        long ngay = System.currentTimeMillis();
        for (int i = 1; i <= soMan; i++) {
            list.add(new ManChoi(i));
        }
        return list;
    }

    private void setControl() {
        recyclerView = findViewById(R.id.recyclerView);

        imgLogo = findViewById(R.id.imgLogo);

        layoutLogo = findViewById(R.id.layoutLogo);
        layoutGlitch = findViewById(R.id.layoutGlitch);

        viewNhieu = findViewById(R.id.viewNhieu);
    }

    private void layThongTinNguoiDung(String maNguoiDung) {
        if (!NetworkHelper.isConnected(ManChoiTimSoDaChoActivity.this)) {

            MessageHelper.error(
                    ManChoiTimSoDaChoActivity.this,
                    "Không có kết nối Internet"
            );

            return;
        }

        LoadingDialog loading =
                new LoadingDialog(ManChoiTimSoDaChoActivity.this);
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