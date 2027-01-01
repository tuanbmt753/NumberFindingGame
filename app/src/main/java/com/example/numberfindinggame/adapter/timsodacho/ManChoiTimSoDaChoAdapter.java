package com.example.numberfindinggame.adapter.timsodacho;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.activity.manchoi.timsodacho.ManChoiTimSoDaChoActivity;
import com.example.numberfindinggame.adapter.MangSongAdapter;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.constant.LoaiKieuChoi;
import com.example.numberfindinggame.dialog.ConfirmDialogManChoi;
import com.example.numberfindinggame.helper.MessageHelper;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.MangSong;
import com.example.numberfindinggame.model.TimSo;
import com.example.numberfindinggame.repository.KieuChoiRepository;
import com.example.numberfindinggame.session.SessionManager;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class ManChoiTimSoDaChoAdapter extends RecyclerView.Adapter<ManChoiTimSoDaChoAdapter.ViewHolder> {

    private Context context;
    private List<TimSo> timSoList;
    private int minSo = -1;
    private int maxSo = -1;

    private int mangChoi;

    private List<MangSong> mangSongList;
    private MangSongAdapter mangSongAdapter;


    private String maNguoiDung;
    private KieuChoiRepository kieuChoiRepository;

    private Class<?> dichDen;
    private Integer manChoi = 0;
    private Integer soCanTim = 0;
    private Integer sizeManChoi = -1;

    private boolean daKetThuc = false;

    public ManChoiTimSoDaChoAdapter(Context context, List<TimSo> timSoList, Integer manChoi, Integer soCanTim, Class<?> dichDen, Integer sizeManChoi) {
        this.context = context;
        this.timSoList = timSoList;
        mangChoi = 5;
        this.dichDen = dichDen;
        this.manChoi = manChoi;
        this.soCanTim = soCanTim;
        this.sizeManChoi = sizeManChoi;

        maNguoiDung = SessionManager.getUserId(context);
        kieuChoiRepository = new KieuChoiRepository();

    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_tim_so_min_max_man_chin, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TimSo timSo = timSoList.get(position);
        holder.tvTimSo.setText(String.valueOf(timSo.getSo()));

        if (timSo.getSo() == -99999) {
            holder.tvTimSo.setTextColor(Color.WHITE);
            holder.tvTimSo.setEnabled(false);
        } else {
            holder.tvTimSo.setTextColor(Color.BLACK);
        }

        //Chỉnh chiều rộng cao tùy màn chơi, và kích cỡ chữ
        int value = 45;
        if (manChoi > 20 && manChoi <= 50) {
            value = 55;
            holder.tvTimSo.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        } else if (manChoi > 50 && manChoi <= 100) {
            value = 55;
            holder.tvTimSo.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        } else if (manChoi > 100 && manChoi <= 200) {
            holder.tvTimSo.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        } else if (manChoi > 200 && manChoi <= 300) {
            holder.tvTimSo.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
            value = 45;
            holder.cardTimSo.setStrokeWidth(0);
        } else if (manChoi > 300) {
            holder.tvTimSo.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
            value = 35;
            holder.cardTimSo.setStrokeWidth(0);
        }

        ViewGroup.LayoutParams params = holder.cardTimSo.getLayoutParams();
        params.width = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, value,
                holder.cardTimSo.getResources().getDisplayMetrics()
        );
        params.height = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, value,
                holder.cardTimSo.getResources().getDisplayMetrics()
        );

        holder.cardTimSo.setLayoutParams(params);

        holder.tvTimSo.setOnClickListener(v -> {
            SoundManager.playButton(context);
            if (mangChoi == 0) {
                menuKetThuc(context, "❌ Rất tiếc!", "\uD83D\uDE22 Bạn đã không hoàn thành màn chơi hiện tại? Hãy chơi lại và cố gắng đạt kết quả tốt hơn.", 2);
            } else {

                if (soCanTim == timSo.getSo()) {
                    timSo.setSo(-99999);
                    notifyItemChanged(position);

                    kiemTraHoanThanh();

                    //Kết thúc màn chơi hiện tại khi tìm thấy tất cả số cần tìm
                    if (daKetThuc == true) {
                        luuKieuChoi();
                    }

                } else {
                    mangChoi = mangChoi - 1;
                    mangSongList.clear();
                    for (int i = 0; i < 5; i++) {
                        mangSongList.add(new MangSong(i < mangChoi));
                    }
                    mangSongAdapter.notifyDataSetChanged();

                    if (mangChoi == 0) {
                        menuKetThuc(context, "❌ Rất tiếc!", "\uD83D\uDE22 Bạn đã không hoàn thành màn chơi hiện tại? Hãy chơi lại và cố gắng đạt kết quả tốt hơn.", 2);
                    }
                }

            }


        });
    }

    private void luuKieuChoi() {
        kieuChoiRepository.luuKieuChoi(
                maNguoiDung,
                LoaiKieuChoi.TIM_SO_DA_CHO,
                manChoi,
                new KieuChoiRepository.OnKieuChoiListener() {

                    @Override
                    public void onSuccess() {
                        int hanhDong = 2;

                        if (dichDen != null) {
                            if (sizeManChoi == manChoi) {
                                hanhDong = 2;
                            } else {
                                hanhDong = 3;
                            }
                        }
                        // Đã lưu hoặc tiến trình cũ đã cao hơn
                        menuKetThuc(context, "✔\uFE0F Thành công", "\uD83C\uDF89 Bạn đã hoàn thành màn chơi hiện tại?", hanhDong);
                    }

                    @Override
                    public void onFailure(String loi) {
                        // Xử lý lỗi
                        MessageHelper.error((Activity) context, loi);
                    }
                }
        );
    }

    private void kiemTraHoanThanh() {
        daKetThuc = true;
        for (int i = 0; i < getItemCount(); i++) {
            TimSo timSo = timSoList.get(i);
            if (soCanTim == timSo.getSo()) {
                daKetThuc = false;
            }
        }
    }

    private void menuKetThuc(Context context, String title, String message, Integer hanhDong) {

        new ConfirmDialogManChoi(context, title, message, hanhDong, new ConfirmDialogManChoi.ConfirmCallback() {
            @Override
            public void onManChoi() {
                SoundManager.playButton(context);
                Intent intent = new Intent(context, ManChoiTimSoDaChoActivity.class);
                context.startActivity(intent);
                ((Activity) context).finish();
            }

            @Override
            public void onChoiLai() {
                SoundManager.playButton(context);
                Intent intent = new Intent(context, context.getClass());

                intent.putExtra(IntentKey.MAN_CHOI, manChoi);
                intent.putExtra(IntentKey.SIZE_MAN_CHOI, sizeManChoi);

                context.startActivity(intent);
                ((Activity) context).finish();
            }

            @Override
            public void onTiepTheo() {
                SoundManager.playButton(context);
                if (dichDen != null) {
                    Intent intent = new Intent(context, dichDen);

                    intent.putExtra(IntentKey.MAN_CHOI, manChoi + 1);
                    intent.putExtra(IntentKey.SIZE_MAN_CHOI, sizeManChoi);

                    context.startActivity(intent);
                    ((Activity) context).finish();
                }
            }
        }).show();

    }

    public int getMangChoi() {
        return mangChoi;
    }

    public void setMangChoi(int mangChoi) {
        this.mangChoi = mangChoi;
    }

    public List<MangSong> getMangSongList() {
        return mangSongList;
    }

    public void setMangSongList(List<MangSong> mangSongList) {
        this.mangSongList = mangSongList;
    }

    public MangSongAdapter getMangSongAdapter() {
        return mangSongAdapter;
    }

    public void setMangSongAdapter(MangSongAdapter mangSongAdapter) {
        this.mangSongAdapter = mangSongAdapter;
    }

    @Override
    public int getItemCount() {
        return timSoList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTimSo;

        MaterialCardView cardTimSo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTimSo = itemView.findViewById(R.id.tvTimSo);
            cardTimSo = itemView.findViewById(R.id.cardTimSo);
        }
    }
}

