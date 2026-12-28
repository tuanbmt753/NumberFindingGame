package com.example.numberfindinggame.adapter.lamtoan;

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
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManBaActivity;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManBonActivity;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManHaiActivity;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManMotActivity;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManNamActivity;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.ManChoi;

import java.util.List;

public class ManChoiLamToanAdapter extends RecyclerView.Adapter<ManChoiLamToanAdapter.ViewHolder> {

    private Context context;
    private List<ManChoi> manChoiList;
    private int manHienTai;

    public ManChoiLamToanAdapter(Context context, List<ManChoi> manChoiList, int manHienTai) {
        this.context = context;
        this.manChoiList = manChoiList;
        this.manHienTai = manHienTai;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_man_choi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ManChoi manChoi = manChoiList.get(position);
        holder.tvManChoi.setText(String.valueOf(manChoi.getManChoi()));

        if (manChoi.getManChoi() == manHienTai) {
            holder.tvManChoi.setBackgroundColor(
                    context.getResources().getColor(R.color.man_hien_tai)
            );
            holder.tvManChoi.setTextColor(context.getResources().getColor(R.color.man_text));
        } else if (manChoi.getManChoi() < manHienTai) {
            holder.tvManChoi.setBackgroundColor(
                    context.getResources().getColor(R.color.man_da_vuot)
            );
            holder.tvManChoi.setTextColor(context.getResources().getColor(R.color.man_text));
        } else {
            holder.tvManChoi.setBackgroundColor(
                    context.getResources().getColor(R.color.man_chua_choi)
            );
            holder.tvManChoi.setTextColor(context.getResources().getColor(R.color.man_text));
        }
        holder.tvManChoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                chonManChoi(holder);
            }
        });

        if (manChoi.getManChoi() <= manHienTai + 1) {
            holder.tvManChoi.setEnabled(true);
            holder.tvManChoi.setTextColor(context.getResources().getColor(R.color.black));
        } else {
            holder.tvManChoi.setEnabled(false);
            holder.tvManChoi.setTextColor(context.getResources().getColor(android.R.color.transparent));
            holder.tvManChoi.setBackgroundColor(context.getResources().getColor(android.R.color.transparent));
        }

    }

    private void chonManChoi(ViewHolder holder) {

        if ("1".equals(holder.tvManChoi.getText().toString())) {
            chuyenManHinh(ManMotActivity.class);
        } else if ("2".equals(holder.tvManChoi.getText().toString())) {
            chuyenManHinh(ManHaiActivity.class);
        } else if ("3".equals(holder.tvManChoi.getText().toString())) {
            chuyenManHinh(ManBaActivity.class);
        } else if ("4".equals(holder.tvManChoi.getText().toString())) {
            chuyenManHinh(ManBonActivity.class);
        } else if ("5".equals(holder.tvManChoi.getText().toString())) {
            chuyenManHinh(ManNamActivity.class);
        }

    }

    private void chuyenManHinh(Class<?> dichDen) {
        Intent intent = new Intent(context, dichDen);
        SoundManager.playButton(context);
        context.startActivity(intent);
        ((Activity) context).finish();
    }


    @Override
    public int getItemCount() {
        return manChoiList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvManChoi;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvManChoi = itemView.findViewById(R.id.tvManChoi);
        }
    }
}

