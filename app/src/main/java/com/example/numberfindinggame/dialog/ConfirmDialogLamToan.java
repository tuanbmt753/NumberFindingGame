package com.example.numberfindinggame.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.adapter.lamtoan.KetQuaLamToanAdapter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ConfirmDialogLamToan {

    private final Dialog dialog;
    private Integer manChoi;

    public ConfirmDialogLamToan(
            Context context,
            String title,
            String phepTinh,
            String dapAn,
            Integer manChoi,
            ConfirmCallback callback
    ) {

        dialog = new Dialog(context);

        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.layout_dialog_confirm_lam_toan);
        dialog.setCancelable(false);

        this.manChoi = manChoi;

        TextView txtTitle = dialog.findViewById(R.id.txtTitle);
        TextView txtMessage = dialog.findViewById(R.id.txtMessage);

        txtTitle.setText(title);
        txtMessage.setText(phepTinh);

        RecyclerView recyclerViewKetQua =
                dialog.findViewById(R.id.recyclerViewKetQua);

        recyclerViewKetQua.setLayoutManager(
                new GridLayoutManager(context, 2)
        );

        List<String> danhSachDapAn = taoDanhSachDapAn(dapAn, manChoi);

        KetQuaLamToanAdapter adapter = new KetQuaLamToanAdapter(
                context,
                danhSachDapAn,
                selectedAnswer -> {
                    if (callback != null) {
                        callback.onChonDapAn(selectedAnswer);
                    }

                    dialog.dismiss();
                }
        );

        recyclerViewKetQua.setAdapter(adapter);
    }

    private List<String> taoDanhSachDapAn(String dapAn, Integer manChoi) {

        List<String> danhSach = new ArrayList<>();

        int dapAnDung = Integer.parseInt(dapAn);

        danhSach.add(dapAn);

        Random random = new Random();

        // Độ lệch tăng theo màn chơi
        int doLech = 5 + (manChoi - 1) * 3;

        // Mức độ gần
        int lechGan = Math.max(1, doLech / 3);

        // Mức độ trung bình
        int lechTrungBinh = Math.max(2, doLech);

        // Mức độ xa
        int lechXa = Math.max(3, doLech * 2);

        // Đáp án sai gần
        danhSach.add(String.valueOf(
                taoDapAnSai(dapAnDung, lechGan, random, danhSach)
        ));

        // Đáp án sai trung bình
        danhSach.add(String.valueOf(
                taoDapAnSai(dapAnDung, lechTrungBinh, random, danhSach)
        ));

        // Đáp án sai xa
        danhSach.add(String.valueOf(
                taoDapAnSai(dapAnDung, lechXa, random, danhSach)
        ));

        Collections.shuffle(danhSach);

        return danhSach;
    }

    private int taoDapAnSai(
            int dapAnDung,
            int doLech,
            Random random,
            List<String> danhSach) {

        int dapAnSai;

        do {
            int lech = random.nextInt(doLech) + 1;

            // Ngẫu nhiên cộng hoặc trừ
            dapAnSai = random.nextBoolean()
                    ? dapAnDung + lech
                    : dapAnDung - lech;

        } while (danhSach.contains(String.valueOf(dapAnSai)));

        return dapAnSai;
    }

    public void show() {
        dialog.show();

        Window window = dialog.getWindow();

        if (window != null) {
            window.setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );

            window.setBackgroundDrawableResource(
                    android.R.color.transparent
            );
        }
    }

    public void dismiss() {
        dialog.dismiss();
    }

    public interface ConfirmCallback {
        void onChonDapAn(String dapAn);
    }
}