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
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManChoiLamToanActivity;
import com.example.numberfindinggame.adapter.MangSongAdapter;
import com.example.numberfindinggame.adapter.timminmax.MapChoiTimMinMaxAdapter;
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

public class ManMotActivity extends AppCompatActivity {

    private RecyclerView recyclerViewTimSo;
    private MapChoiTimMinMaxAdapter mapChoiTimMinMaxAdapter;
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

        khoiTao();
        menuManChoiManager = new MenuManChoiManager(this, ManChoiTimMinMaxActivity.class, manChoi, sizeManChoi);

        HieuUngHelper.xuatHienLanLuot(
                recyclerViewTimSo,
                400,
                100
        );

    }

    private void khoiTaoManChoi() {


        if (manChoi == 1) {
            soCanTim = 1;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 10; //số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 4; //item cần thêm vào danh sách
        } else if (manChoi == 2) {
            soCanTim = 2;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 10;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 8; //item cần thêm vào danh sách
        } else if (manChoi == 3) {
            soCanTim = 3;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 12;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 12; //item cần thêm vào danh sách
        } else if (manChoi == 4) {
            soCanTim = 4;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 20;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 16; //item cần thêm vào danh sách
        } else if (manChoi == 5) {
            soCanTim = 5;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 20;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 16; //item cần thêm vào danh sách
        } else if (manChoi == 6) {
            soCanTim = 6;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 30;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 20; //item cần thêm vào danh sách
        } else if (manChoi == 7) {
            soCanTim = 7;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 30;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 20; //item cần thêm vào danh sách
        } else if (manChoi == 8) {
            soCanTim = 8;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 30;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 20; //item cần thêm vào danh sách
        } else if (manChoi == 9) {
            soCanTim = 9;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 40;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        } else if (manChoi == 10) {
            soCanTim = 10;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 50;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 11) {
            soCanTim = 11;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 50;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 12) {
            soCanTim = 12;
            loaiTimSo = LoaiTimSo.TIM_MAX;
            maxShuffle = 50;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 13) {
            soCanTim = 13;
            loaiTimSo = LoaiTimSo.TIM_MAX;
            maxShuffle = 55;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 14) {
            soCanTim = 14;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 55;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 15) {
            soCanTim = 15;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 60;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 16) {
            soCanTim = 16;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 65;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 17) {
            soCanTim = 17;
            loaiTimSo = LoaiTimSo.TIM_MAX;
            maxShuffle = 65;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 18) {
            soCanTim = 18;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 65;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 19) {
            soCanTim = 19;
            loaiTimSo = LoaiTimSo.TIM_MIN;
            maxShuffle = 65;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        } else if (manChoi == 20) {
            soCanTim = 20;
            loaiTimSo = LoaiTimSo.TIM_MAX;
            maxShuffle = 65;//số phần tử sẽ được thêm vào và được sắp xếp nghẫu nghiên
            soCanThem = 30; //item cần thêm vào danh sách

            txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

        }


        khoiTaoCauHoi();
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

        List<Integer> dsSo = new ArrayList<>();

        for (int i = 1; i <= maxShuffle; i++) {
            dsSo.add(i);
        }

        Collections.shuffle(dsSo);

        timSoList.clear();

        for (int i = 0; i < soCanThem; i++) {
            timSoList.add(new TimSo(dsSo.get(i)));
        }

        mapChoiTimMinMaxAdapter = new MapChoiTimMinMaxAdapter(this, timSoList, manChoi, soCanTim, ManMotActivity.class, loaiTimSo, sizeManChoi);
        recyclerViewTimSo.setLayoutManager(new GridLayoutManager(this, 4));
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