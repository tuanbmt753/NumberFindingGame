package com.example.numberfindinggame.activity.manchoi.timminmax;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManChoiLamToanActivity;
import com.example.numberfindinggame.adapter.MangSongAdapter;
import com.example.numberfindinggame.adapter.timminmax.MapChoiTimMinMaxAdapter;
import com.example.numberfindinggame.constant.LoaiTimSo;
import com.example.numberfindinggame.helper.DocSoHelper;
import com.example.numberfindinggame.helper.HieuUngHelper;
import com.example.numberfindinggame.manager.MenuManChoiManager;
import com.example.numberfindinggame.model.MangSong;
import com.example.numberfindinggame.model.TimSo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ManMuoiMotActivity extends AppCompatActivity {

    private RecyclerView recyclerViewTimSo;
    private MapChoiTimMinMaxAdapter mapChoiTimMinMaxAdapter;
    private List<TimSo> timSoList = new ArrayList<>();
    private RecyclerView rvMang;
    private List<MangSong> mangSongList = new ArrayList<>();
    private MangSongAdapter mangSongAdapter;

    private Context context;

    private TextView txtManChoi, txtCauHoi;

    private MenuManChoiManager menuManChoiManager;
    private Integer soCanTim = -1;
    private Integer manChoi = -1;
    private String loaiTimSo = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_man_ba);

        menuManChoiManager = new MenuManChoiManager(this, ManChoiLamToanActivity.class, manChoi);
        setControl();
        setEvent();

    }

    private void setEvent() {
        soCanTim = 11;
        manChoi = 11;
        loaiTimSo = LoaiTimSo.TIM_MIN;

        String cauHoi = "";

        if (loaiTimSo.equals(LoaiTimSo.TIM_MAX)) {
            cauHoi = "số lớn nhất";
        } else if (loaiTimSo.equals(LoaiTimSo.TIM_MIN)) {
            cauHoi = "số nhỏ nhất";
        }

        txtManChoi.setText("Màn " + DocSoHelper.docSo(manChoi));
        txtCauHoi.setText("Tìm " + DocSoHelper.docSo(soCanTim) + " " + cauHoi + " trong các số sau ?");

        txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        context = ManMuoiMotActivity.this;
        khoiTao();
        HieuUngHelper.xuatHienLanLuot(
                recyclerViewTimSo,
                400,
                100
        );


    }


    private void khoiTao() {
        List<Integer> dsSo = new ArrayList<>();

        for (int i = 1; i <= 50; i++) {
            dsSo.add(i);
        }

        Collections.shuffle(dsSo);

        timSoList.clear();

        for (int i = 0; i < 30; i++) {
            timSoList.add(new TimSo(dsSo.get(i)));
        }

        mapChoiTimMinMaxAdapter = new MapChoiTimMinMaxAdapter(this, timSoList, manChoi, soCanTim, ManMuoiHaiActivity.class, loaiTimSo);
        recyclerViewTimSo.setLayoutManager(new GridLayoutManager(this, 5));
        recyclerViewTimSo.setAdapter(mapChoiTimMinMaxAdapter);

        rvMang.setLayoutManager(
                new LinearLayoutManager(this,
                        LinearLayoutManager.HORIZONTAL,
                        false));


        int soMangCon = mapChoiTimMinMaxAdapter.getMangChoi();

        for (int i = 0; i < 5; i++) {
            mangSongList.add(new MangSong(i < soMangCon));
        }

        mangSongAdapter = new MangSongAdapter(mangSongList);
        rvMang.setAdapter(mangSongAdapter);

        mapChoiTimMinMaxAdapter.setMangSongList(mangSongList);
        mapChoiTimMinMaxAdapter.setMangSongAdapter(mangSongAdapter);
    }

    private void setControl() {
        recyclerViewTimSo = findViewById(R.id.recyclerViewTimSo);
        rvMang = findViewById(R.id.rvMang);

        txtManChoi = findViewById(R.id.txtManChoi);
        txtCauHoi = findViewById(R.id.txtCauHoi);
    }


}