package com.example.numberfindinggame.adapter.bangxephang;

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
import com.example.numberfindinggame.activity.bangxephang.BangXepHangActivity;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManChoiLamToanActivity;
import com.example.numberfindinggame.activity.manchoi.timminmax.ManChoiTimMinMaxActivity;
import com.example.numberfindinggame.activity.manchoi.timsodacho.ManChoiTimSoDaChoActivity;
import com.example.numberfindinggame.activity.manchoi.timsogiongnhau.ManChoiTimSoGiongNhauActivity;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.constant.LoaiKieuChoi;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.ChonKieuChoi;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class ChonXemXepHangAdapter extends RecyclerView.Adapter<ChonXemXepHangAdapter.ViewHolder> {

    private Context context;
    private List<ChonKieuChoi> chonKieuChoiList;

    public ChonXemXepHangAdapter(Context context, List<ChonKieuChoi> chonKieuChoiList) {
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

        holder.tvGhiChu.setVisibility(View.GONE);

        holder.cardKieuChoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SoundManager.playButton(context);
                chuyenManHinh(chonKieuChoi);
            }
        });
    }

    private void chuyenManHinh(ChonKieuChoi chonKieuChoi) {
        Intent intent = new Intent(context, BangXepHangActivity.class);
        intent.putExtra(IntentKey.LOAI_KIEU_CHOI, chonKieuChoi.getMa());
        context.startActivity(intent);
        ((Activity) context).finish();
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

