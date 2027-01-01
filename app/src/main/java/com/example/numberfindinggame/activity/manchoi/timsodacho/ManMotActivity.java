package com.example.numberfindinggame.activity.manchoi.timsodacho;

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
import com.example.numberfindinggame.adapter.timsodacho.ManChoiTimSoDaChoAdapter;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.helper.DocSoHelper;
import com.example.numberfindinggame.helper.HieuUngHelper;
import com.example.numberfindinggame.manager.MenuManChoiManager;
import com.example.numberfindinggame.model.MangSong;
import com.example.numberfindinggame.model.TimSo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ManMotActivity extends AppCompatActivity {

    private RecyclerView recyclerViewTimSo;
    private ManChoiTimSoDaChoAdapter manChoiTimSoDaChoAdapter;
    private List<TimSo> timSoList = new ArrayList<>();


    private RecyclerView rvMang;
    private List<MangSong> mangSongList = new ArrayList<>();
    private MangSongAdapter mangSongAdapter;
    private TextView txtManChoi, txtCauHoi;
    private MenuManChoiManager menuManChoiManager;

    private Integer soCanTim = 1;
    private Integer manChoi = 1;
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


        HieuUngHelper.xuatHienLanLuot(
                recyclerViewTimSo,
                400,
                100
        );

    }

    private void khoiTaoManChoi() {
        cauHinhManChoi(manChoi);
    }


    private void cauHinhManChoi(int manChoi) {

        Random random = new Random();

        // Phạm vi số ngẫu nhiên tăng theo màn
        maxShuffle = 10 + (manChoi - 1) * 5;

        // Số phần tử khác nhau cần thêm
        soCanThem = 3 + (manChoi - 1);

        // Số lần xuất hiện của số cần tìm tăng theo màn
        int soLanXuatHien = 2 + (manChoi - 1) / 10;

        // Chọn ngẫu nhiên số cần tìm
        soCanTim = random.nextInt(maxShuffle) + 1;

        List<Integer> dsSo = new ArrayList<>();

        // Tạo danh sách số, loại trừ số cần tìm
        for (int i = 1; i <= maxShuffle; i++) {
            if (i != soCanTim) {
                dsSo.add(i);
            }
        }

        // Trộn danh sách
        Collections.shuffle(dsSo);

        timSoList.clear();

        // Thêm các số ngẫu nhiên không trùng nhau
        for (int i = 0; i < soCanThem; i++) {
            timSoList.add(new TimSo(dsSo.get(i)));
        }

        // Thêm số cần tìm nhiều lần
        for (int i = 0; i < soLanXuatHien; i++) {
            timSoList.add(new TimSo(soCanTim));
        }

        // Trộn toàn bộ danh sách để số cần tìm nằm ở vị trí ngẫu nhiên
        Collections.shuffle(timSoList);
    }

    private void khoiTaoCauHoi() {
        txtManChoi.setText("Màn " + DocSoHelper.docSo(manChoi));
        txtCauHoi.setText("Tìm tất cả số " + DocSoHelper.docSo(soCanTim) + " có trong danh sách sau ?");
    }


    private void khoiTao() {

        if (getIntent().hasExtra(IntentKey.MAN_CHOI)) {
            manChoi = getIntent().getIntExtra(IntentKey.MAN_CHOI, 1);
            sizeManChoi = getIntent().getIntExtra(IntentKey.SIZE_MAN_CHOI, 1);
            //MessageHelper.success(this, "Man choi:" + manChoi);
        }

        menuManChoiManager = new MenuManChoiManager(this, ManChoiTimSoDaChoActivity.class, manChoi, sizeManChoi);

        khoiTaoManChoi();
        khoiTaoCauHoi();


        manChoiTimSoDaChoAdapter = new ManChoiTimSoDaChoAdapter(this, timSoList, manChoi, soCanTim, ManMotActivity.class, sizeManChoi);
        int spanCount = 4;
        if (manChoi >= 100 && manChoi <= 200) {
            spanCount = 5;
        } else if (manChoi > 200 && manChoi <= 300) {
            spanCount = 6;
        } else if (manChoi > 300) {
            spanCount = 8;
        }

        recyclerViewTimSo.setLayoutManager(new GridLayoutManager(this, spanCount));
        recyclerViewTimSo.setAdapter(manChoiTimSoDaChoAdapter);

        rvMang.setLayoutManager(
                new LinearLayoutManager(this,
                        LinearLayoutManager.HORIZONTAL,
                        false));


        int soMangCon = manChoiTimSoDaChoAdapter.getMangChoi();

        for (int i = 0; i < 5; i++) {
            mangSongList.add(new MangSong(i < soMangCon));
        }

        mangSongAdapter = new MangSongAdapter(mangSongList);
        rvMang.setAdapter(mangSongAdapter);

        manChoiTimSoDaChoAdapter.setMangSongList(mangSongList);
        manChoiTimSoDaChoAdapter.setMangSongAdapter(mangSongAdapter);
    }

    private void setControl() {
        recyclerViewTimSo = findViewById(R.id.recyclerViewTimSo);
        rvMang = findViewById(R.id.rvMang);

        txtManChoi = findViewById(R.id.txtManChoi);
        txtCauHoi = findViewById(R.id.txtCauHoi);
    }
}