package com.example.numberfindinggame.activity.manchoi.timminmax;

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
import com.example.numberfindinggame.adapter.timminmax.ManChoiTimMinMaxAdapter;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.constant.LoaiTimSo;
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
    private ManChoiTimMinMaxAdapter manChoiTimMinMaxAdapter;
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
        menuManChoiManager = new MenuManChoiManager(this, ManChoiTimMinMaxActivity.class, manChoi, sizeManChoi);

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

        // Số lượng cần tìm tăng theo màn chơi
        soCanTim = 1 + (manChoi - 1) / 5;

        // Phạm vi số tăng theo màn chơi
        maxShuffle = 10 + (manChoi - 1) * 5;

        // Số phần tử cần thêm tăng theo màn chơi
        soCanThem = 4 + (manChoi - 1);

        // Ngẫu nhiên TIM_MIN hoặc TIM_MAX
        loaiTimSo = new Random().nextBoolean()
                ? LoaiTimSo.TIM_MIN
                : LoaiTimSo.TIM_MAX;
    }

    private void khoiTaoCauHoi() {
        String cauHoi = "";

        if (loaiTimSo.equals(LoaiTimSo.TIM_MAX)) {
            cauHoi = "số lớn nhất";
        } else if (loaiTimSo.equals(LoaiTimSo.TIM_MIN)) {
            cauHoi = "số nhỏ nhất";
        }

        txtManChoi.setText("Màn " + DocSoHelper.docSo(manChoi));
        txtCauHoi.setText("Tìm " + DocSoHelper.docSo(soCanTim) + " " + cauHoi + " trong các số sau ?");
    }


    private void khoiTao() {

        if (getIntent().hasExtra(IntentKey.MAN_CHOI)) {
            manChoi = getIntent().getIntExtra(IntentKey.MAN_CHOI, 1);
            sizeManChoi = getIntent().getIntExtra(IntentKey.SIZE_MAN_CHOI, 1);
            //MessageHelper.success(this, "Man choi:" + manChoi);
        }

        khoiTaoManChoi();
        khoiTaoCauHoi();

        List<Integer> dsSo = new ArrayList<>();

        for (int i = 1; i <= maxShuffle; i++) {
            dsSo.add(i);
        }

        Collections.shuffle(dsSo);

        timSoList.clear();

        for (int i = 0; i < soCanThem; i++) {
            timSoList.add(new TimSo(dsSo.get(i)));
        }

        manChoiTimMinMaxAdapter = new ManChoiTimMinMaxAdapter(this, timSoList, manChoi, soCanTim, ManMotActivity.class, loaiTimSo, sizeManChoi);

        int spanCount = 4;
        if (manChoi >= 100 && manChoi <= 200) {
            spanCount = 5;
        } else if (manChoi > 200 && manChoi <= 300) {
            spanCount = 6;
        } else if (manChoi > 300) {
            spanCount = 8;
        }

        recyclerViewTimSo.setLayoutManager(new GridLayoutManager(this, spanCount));
        recyclerViewTimSo.setAdapter(manChoiTimMinMaxAdapter);
        rvMang.setLayoutManager(
                new LinearLayoutManager(this,
                        LinearLayoutManager.HORIZONTAL,
                        false));


        int soMangCon = manChoiTimMinMaxAdapter.getMangChoi();

        for (int i = 0; i < 5; i++) {
            mangSongList.add(new MangSong(i < soMangCon));
        }

        mangSongAdapter = new MangSongAdapter(mangSongList);
        rvMang.setAdapter(mangSongAdapter);

        manChoiTimMinMaxAdapter.setMangSongList(mangSongList);
        manChoiTimMinMaxAdapter.setMangSongAdapter(mangSongAdapter);
    }

    private void setControl() {
        recyclerViewTimSo = findViewById(R.id.recyclerViewTimSo);
        rvMang = findViewById(R.id.rvMang);

        txtManChoi = findViewById(R.id.txtManChoi);
        txtCauHoi = findViewById(R.id.txtCauHoi);
    }
}