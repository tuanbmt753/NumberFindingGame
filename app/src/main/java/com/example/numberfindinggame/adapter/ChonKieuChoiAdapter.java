package com.example.numberfindinggame.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManChoiLamToanActivity;
import com.example.numberfindinggame.activity.manchoi.timminmax.ManChoiTimMinMaxActivity;
import com.example.numberfindinggame.activity.manchoi.timsodacho.ManChoiTimSoDaChoActivity;
import com.example.numberfindinggame.activity.manchoi.timsogiongnhau.ManChoiTimSoGiongNhauActivity;
import com.example.numberfindinggame.constant.LoaiKieuChoi;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.ChonKieuChoi;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class ChonKieuChoiAdapter extends RecyclerView.Adapter<ChonKieuChoiAdapter.ViewHolder> {

    private Context context;
    private List<ChonKieuChoi> chonKieuChoiList;

    public ChonKieuChoiAdapter(Context context, List<ChonKieuChoi> chonKieuChoiList) {
        this.context = context;
        this.chonKieuChoiList = chonKieuChoiList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_chon_kieu_choi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ChonKieuChoi chonKieuChoi = chonKieuChoiList.get(position);
        holder.tvTenKieuChoi.setText(chonKieuChoi.getTenKieuChoi());
        holder.tvGhiChu.setText(chonKieuChoi.getChuThich());

        holder.cardKieuChoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SoundManager.playButton(context);
                chuyenManHinh(chonKieuChoi);
            }
        });
    }

    private void chuyenManHinh(ChonKieuChoi chonKieuChoi) {
        if (chonKieuChoi.getMa().equals(LoaiKieuChoi.TIM_MIN_MAX)) {
            Intent intent = new Intent(context, ManChoiTimMinMaxActivity.class);
            context.startActivity(intent);
            ((Activity) context).finish();
        } else if (chonKieuChoi.getMa().equals(LoaiKieuChoi.LAM_TOAN)) {
            Intent intent = new Intent(context, ManChoiLamToanActivity.class);
            context.startActivity(intent);
            ((Activity) context).finish();
        } else if (chonKieuChoi.getMa().equals(LoaiKieuChoi.TIM_SO_GIONG_NHAU)) {
            Intent intent = new Intent(context, ManChoiTimSoGiongNhauActivity.class);
            context.startActivity(intent);
            ((Activity) context).finish();
        }
        else if (chonKieuChoi.getMa().equals(LoaiKieuChoi.TIM_SO_DA_CHO)) {
            Intent intent = new Intent(context, ManChoiTimSoDaChoActivity.class);
            context.startActivity(intent);
            ((Activity) context).finish();
        }

    }


    @Override
    public int getItemCount() {
        return chonKieuChoiList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenKieuChoi, tvGhiChu;
        MaterialCardView cardKieuChoi;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenKieuChoi = itemView.findViewById(R.id.tvTenKieuChoi);
            tvGhiChu = itemView.findViewById(R.id.tvGhiChu);

            cardKieuChoi = itemView.findViewById(R.id.cardKieuChoi);
        }
    }
}

