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
    private Integer donVi;

    public ConfirmDialogLamToan(
            Context context,
            String title,
            String phepTinh,
            String dapAn,
            Integer donVi,
            ConfirmCallback callback
    ) {

        dialog = new Dialog(context);

        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.layout_dialog_confirm_lam_toan);
        dialog.setCancelable(false);

        this.donVi = donVi;

        TextView txtTitle = dialog.findViewById(R.id.txtTitle);
        TextView txtMessage = dialog.findViewById(R.id.txtMessage);

        txtTitle.setText(title);
        txtMessage.setText(phepTinh);

        RecyclerView recyclerViewKetQua =
                dialog.findViewById(R.id.recyclerViewKetQua);

        recyclerViewKetQua.setLayoutManager(
                new GridLayoutManager(context, 3)
        );

        List<String> danhSachDapAn = taoDanhSachDapAn(dapAn);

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

    private List<String> taoDanhSachDapAn(String dapAn) {

        List<String> danhSach = new ArrayList<>();

        int dapAnDung = Integer.parseInt(dapAn);

        danhSach.add(dapAn);

        Random random = new Random();

        while (danhSach.size() < 3) {


            int dapAnSai = random.nextInt(9) + 1;

            if (dapAnDung > 10) {
                if (donVi == 2) {
                    dapAnSai = random.nextInt(100) + 1;
                }
            }


            if (dapAnSai != dapAnDung &&
                    !danhSach.contains(String.valueOf(dapAnSai))) {

                danhSach.add(String.valueOf(dapAnSai));
            }
        }

        Collections.shuffle(danhSach);

        return danhSach;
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