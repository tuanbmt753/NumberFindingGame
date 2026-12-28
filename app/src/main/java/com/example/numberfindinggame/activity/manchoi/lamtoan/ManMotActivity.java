package com.example.numberfindinggame.activity.manchoi.lamtoan;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.activity.home.TrangChuActivity;
import com.example.numberfindinggame.adapter.lamtoan.MapChoiLamToanAdapter;
import com.example.numberfindinggame.adapter.MangSongAdapter;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.helper.DocSoHelper;
import com.example.numberfindinggame.helper.HieuUngHelper;
import com.example.numberfindinggame.helper.LamToanHelper;
import com.example.numberfindinggame.helper.MessageHelper;
import com.example.numberfindinggame.manager.MenuManChoiManager;
import com.example.numberfindinggame.model.LamToan;
import com.example.numberfindinggame.model.MangSong;

import java.util.ArrayList;
import java.util.List;

public class ManMotActivity extends AppCompatActivity {

    private RecyclerView recyclerViewLamToan;
    private MapChoiLamToanAdapter mapChoiLamToanAdapter;
    private List<LamToan> lamToanList = new ArrayList<>();


    private RecyclerView rvMang;
    private List<MangSong> mangSongList = new ArrayList<>();
    private MangSongAdapter mangSongAdapter;

    private MenuManChoiManager menuManChoiManager;

    private TextView txtManChoi, txtCauHoi;
    private Integer manChoi = -1;
    private Integer soPhepTinh = -1;

    private Integer sizeManChoi = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_man_mot_lam_toan);

        setControl();
        setEvent();

    }

    private void setEvent() {

        if (getIntent().hasExtra(IntentKey.MAN_CHOI)) {
            manChoi = getIntent().getIntExtra(IntentKey.MAN_CHOI, 1);
            sizeManChoi = getIntent().getIntExtra(IntentKey.SIZE_MAN_CHOI, 1);
            //MessageHelper.success(this, "Man choi:" + manChoi);
        }

        menuManChoiManager = new MenuManChoiManager(this, ManChoiLamToanActivity.class, manChoi, sizeManChoi);

        txtManChoi.setText("Màn " + DocSoHelper.docSo(manChoi));
        txtCauHoi.setText("Hoàn thành các phép tính sau ?");

        khoiTao();
        HieuUngHelper.xuatHienLanLuot(
                recyclerViewLamToan,
                400,
                100
        );

    }

    private void khoiTaoManChoi() {

        Integer taoPhepTinhNgauNhien = 0;

        if (manChoi == 1) {
            soPhepTinh = 1;
            taoPhepTinhNgauNhien = 1;

        } else if (manChoi == 2) {
            soPhepTinh = 2;
            taoPhepTinhNgauNhien = 1;

        } else if (manChoi == 3) {
            soPhepTinh = 3;
            taoPhepTinhNgauNhien = 1;

        } else if (manChoi == 4) {
            soPhepTinh = 4;
            taoPhepTinhNgauNhien = 1;

        } else if (manChoi == 5) {
            soPhepTinh = 4;
            taoPhepTinhNgauNhien = 2;

        } else if (manChoi == 6) {
            soPhepTinh = 5;
            taoPhepTinhNgauNhien = 1;

        } else if (manChoi == 7) {
            soPhepTinh = 5;
            taoPhepTinhNgauNhien = 2;

        } else if (manChoi == 8) {
            soPhepTinh = 6;
            taoPhepTinhNgauNhien = 1;

        } else if (manChoi == 9) {
            soPhepTinh = 6;
            taoPhepTinhNgauNhien = 2;

        }


        if (taoPhepTinhNgauNhien == 1) {
            LamToanHelper.taoPhepTinhNgauNhienKetQuaTuMotDenChin(soPhepTinh, lamToanList);
        } else if (taoPhepTinhNgauNhien == 2) {
            LamToanHelper.taoPhepTinhNgauNhienLonHonKhong(soPhepTinh, lamToanList);
        }

    }

    private void khoiTao() {
        khoiTaoManChoi();

        mapChoiLamToanAdapter = new MapChoiLamToanAdapter(this, lamToanList, manChoi, ManMotActivity.class, sizeManChoi);
        recyclerViewLamToan.setLayoutManager(new GridLayoutManager(this, 1));
        recyclerViewLamToan.setAdapter(mapChoiLamToanAdapter);

        rvMang.setLayoutManager(
                new LinearLayoutManager(this,
                        LinearLayoutManager.HORIZONTAL,
                        false));


        int soMangCon = mapChoiLamToanAdapter.getMangChoi();

        for (int i = 0; i < 5; i++) {
            mangSongList.add(new MangSong(i < soMangCon));
        }

        mangSongAdapter = new MangSongAdapter(mangSongList);
        rvMang.setAdapter(mangSongAdapter);

        mapChoiLamToanAdapter.setMangSongList(mangSongList);
        mapChoiLamToanAdapter.setMangSongAdapter(mangSongAdapter);
    }

    private void setControl() {
        recyclerViewLamToan = findViewById(R.id.recyclerViewLamToan);
        rvMang = findViewById(R.id.rvMang);

        txtManChoi = findViewById(R.id.txtManChoi);
        txtCauHoi = findViewById(R.id.txtCauHoi);
    }
}