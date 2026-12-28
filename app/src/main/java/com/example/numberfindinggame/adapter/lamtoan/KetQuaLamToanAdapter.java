package com.example.numberfindinggame.adapter.lamtoan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;

import java.util.List;

public class KetQuaLamToanAdapter extends RecyclerView.Adapter<KetQuaLamToanAdapter.ViewHolder> {

    private Context context;
    private List<String> ketQuaList;
    private OnChonDapAnListener listener;

    public KetQuaLamToanAdapter(
            Context context,
            List<String> ketQuaList,
            OnChonDapAnListener listener
    ) {
        this.context = context;
        this.ketQuaList = ketQuaList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_ket_qua_lam_toan, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        String ketQua = ketQuaList.get(position);

        holder.tvKetQua.setText(ketQua);


        holder.tvKetQua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (listener != null) {
                    listener.onChonDapAn(ketQua);
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return ketQuaList.size();
    }

    public interface OnChonDapAnListener {
        void onChonDapAn(String dapAn);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvKetQua;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvKetQua = itemView.findViewById(R.id.tvKetQua);
        }
    }
}