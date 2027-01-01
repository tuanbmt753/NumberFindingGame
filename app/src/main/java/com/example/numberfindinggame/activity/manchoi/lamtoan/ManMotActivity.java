package com.example.numberfindinggame.activity.manchoi.lamtoan;

import android.os.Bundle;
import android.util.TypedValue;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.adapter.lamtoan.ManChoiLamToanAdapter;
import com.example.numberfindinggame.adapter.MangSongAdapter;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.helper.DocSoHelper;
import com.example.numberfindinggame.helper.HieuUngHelper;
import com.example.numberfindinggame.helper.LamToanHelper;
import com.example.numberfindinggame.manager.MenuManChoiManager;
import com.example.numberfindinggame.model.LamToan;
import com.example.numberfindinggame.model.MangSong;

import java.util.ArrayList;
import java.util.List;

public class ManMotActivity extends AppCompatActivity {

    private RecyclerView recyclerViewLamToan;
    private ManChoiLamToanAdapter manChoiLamToanAdapter;
    private List<LamToan> lamToanList = new ArrayList<>();


    private RecyclerView rvMang;
    private List<MangSong> mangSongList = new ArrayList<>();
    private MangSongAdapter mangSongAdapter;

    private MenuManChoiManager menuManChoiManager;

    private TextView txtManChoi, txtCauHoi;
    private Integer manChoi = -1;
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
        txtManChoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        txtCauHoi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);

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

        LamToanHelper lamToanHelper = new LamToanHelper();
        lamToanHelper.cauHinhPhepTinh(manChoi);
        lamToanHelper.taoPhepTinhNgauNhien(
                lamToanList
        );
    }

    private void khoiTao() {
        khoiTaoManChoi();

        manChoiLamToanAdapter = new ManChoiLamToanAdapter(this, lamToanList, manChoi, ManMotActivity.class, sizeManChoi);
        recyclerViewLamToan.setLayoutManager(new GridLayoutManager(this, 1));
        recyclerViewLamToan.setAdapter(manChoiLamToanAdapter);

        rvMang.setLayoutManager(
                new LinearLayoutManager(this,
                        LinearLayoutManager.HORIZONTAL,
                        false));


        int soMangCon = manChoiLamToanAdapter.getMangChoi();

        for (int i = 0; i < 5; i++) {
            mangSongList.add(new MangSong(i < soMangCon));
        }

        mangSongAdapter = new MangSongAdapter(mangSongList);
        rvMang.setAdapter(mangSongAdapter);

        manChoiLamToanAdapter.setMangSongList(mangSongList);
        manChoiLamToanAdapter.setMangSongAdapter(mangSongAdapter);
    }

    private void setControl() {
        recyclerViewLamToan = findViewById(R.id.recyclerViewLamToan);
        rvMang = findViewById(R.id.rvMang);

        txtManChoi = findViewById(R.id.txtManChoi);
        txtCauHoi = findViewById(R.id.txtCauHoi);
    }
}