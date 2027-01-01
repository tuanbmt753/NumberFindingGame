package com.example.numberfindinggame.activity.manchoi.timsogiongnhau;

import android.os.Bundle;
import android.util.TypedValue;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.adapter.MangSongAdapter;
import com.example.numberfindinggame.adapter.timsogiongnhau.ManChoiTimSoGiongNhauAdapter;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.constant.LoaiTimSo;
import com.example.numberfindinggame.helper.DocSoHelper;
import com.example.numberfindinggame.helper.HieuUngHelper;
import com.example.numberfindinggame.manager.MenuManChoiManager;
import com.example.numberfindinggame.model.MangSong;
import com.example.numberfindinggame.model.TimSo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class ManMotActivity extends AppCompatActivity {

    private RecyclerView recyclerViewTimSo;
    private ManChoiTimSoGiongNhauAdapter manChoiTimSoGiongNhauAdapter;
    private List<TimSo> timSoList = new ArrayList<>();


    private RecyclerView rvMang;
    private List<MangSong> mangSongList = new ArrayList<>();
    private MangSongAdapter mangSongAdapter;
    private TextView txtManChoi, txtCauHoi;
    private MenuManChoiManager menuManChoiManager;

    private Integer soCanTim = 1;
    private Integer manChoi = 1;
    private String loaiTimSo = LoaiTimSo.TIM_MIN;
    ;

    private Integer maxShuffle = -1;
    private Integer soCanThem = -1;
    private Integer sizeManChoi = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_man_ba);


        setControl();
        setEvent();

    }

    private void setEvent() {
        txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        khoiTao();
        menuManChoiManager = new MenuManChoiManager(this, ManChoiTimSoGiongNhauActivity.class, manChoi, sizeManChoi);

        HieuUngHelper.xuatHienLanLuot(
                recyclerViewTimSo,
                400,
                100
        );

    }

    private void khoiTaoCauHoi() {
        String cauHoi = "";

        if (loaiTimSo.equals(LoaiTimSo.TIM_MAX)) {
            cauHoi = "số lớn nhất";
        } else if (loaiTimSo.equals(LoaiTimSo.TIM_MIN)) {
            cauHoi = "số nhỏ nhất";
        }

        txtManChoi.setText("Màn " + DocSoHelper.docSo(manChoi));
        txtCauHoi.setText("Tìm tất cả số giống nhau trong các số sau ?");
    }


    private void khoiTao() {

        if (getIntent().hasExtra(IntentKey.MAN_CHOI)) {
            manChoi = getIntent().getIntExtra(IntentKey.MAN_CHOI, 1);
            sizeManChoi = getIntent().getIntExtra(IntentKey.SIZE_MAN_CHOI, 1);
            //MessageHelper.success(this, "Man choi:" + manChoi);
        }

        khoiTaoCauHoi();
        taoDanhSachSoNgauNhien(manChoi);

        manChoiTimSoGiongNhauAdapter = new ManChoiTimSoGiongNhauAdapter(this, timSoList, manChoi, ManMotActivity.class, sizeManChoi);
        int spanCount = 4;
        if (manChoi >= 100 && manChoi <= 200) {
            spanCount = 5;
        } else if (manChoi > 200 && manChoi <= 300) {
            spanCount = 6;
        } else if (manChoi > 300) {
            spanCount = 8;
        }

        recyclerViewTimSo.setLayoutManager(new GridLayoutManager(this, spanCount));
        recyclerViewTimSo.setAdapter(manChoiTimSoGiongNhauAdapter);

        rvMang.setLayoutManager(
                new LinearLayoutManager(this,
                        LinearLayoutManager.HORIZONTAL,
                        false));


        int soMangCon = manChoiTimSoGiongNhauAdapter.getMangChoi();

        for (int i = 0; i < 5; i++) {
            mangSongList.add(new MangSong(i < soMangCon));
        }

        mangSongAdapter = new MangSongAdapter(mangSongList);
        rvMang.setAdapter(mangSongAdapter);

        manChoiTimSoGiongNhauAdapter.setMangSongList(mangSongList);
        manChoiTimSoGiongNhauAdapter.setMangSongAdapter(mangSongAdapter);
    }

    private void taoDanhSachSoNgauNhien(int manChoi) {

        if (manChoi <= 0) return;

        Random random = new Random();

        // Số lượng phần tử tăng theo màn chơi
        int soCanThem = 4 + manChoi * 2;

        // Cứ 2 màn chơi tăng thêm 1 cặp
        int soCap = (manChoi + 1) / 2;

        // Số lượng số lẻ
        int soLe = soCanThem - (soCap * 2);

        List<Integer> dsSo = new ArrayList<>();

        // Lưu những số đã sử dụng
        Set<Integer> soDaDung = new HashSet<>();

        // Giới hạn số ngẫu nhiên tăng theo màn
        int gioiHanSo = Math.max(100, soCanThem * 3);

        // Tạo các cặp số giống nhau
        for (int i = 0; i < soCap; i++) {

            int so;

            do {
                so = random.nextInt(gioiHanSo) + 1;
            } while (soDaDung.contains(so));

            soDaDung.add(so);

            dsSo.add(so);
            dsSo.add(so);
        }

        // Tạo các số còn lại không trùng nhau
        for (int i = 0; i < soLe; i++) {

            int so;

            do {
                so = random.nextInt(gioiHanSo) + 1;
            } while (soDaDung.contains(so));

            soDaDung.add(so);

            dsSo.add(so);
        }

        // Trộn ngẫu nhiên
        Collections.shuffle(dsSo);

        timSoList.clear();

        for (int so : dsSo) {
            timSoList.add(new TimSo(so));
        }
    }

    private void setControl() {
        recyclerViewTimSo = findViewById(R.id.recyclerViewTimSo);
        rvMang = findViewById(R.id.rvMang);

        txtManChoi = findViewById(R.id.txtManChoi);
        txtCauHoi = findViewById(R.id.txtCauHoi);
    }
}