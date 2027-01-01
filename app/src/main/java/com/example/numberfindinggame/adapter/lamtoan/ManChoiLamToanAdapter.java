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
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManChoiLamToanActivity;
import com.example.numberfindinggame.adapter.MangSongAdapter;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.constant.LoaiKieuChoi;
import com.example.numberfindinggame.dialog.ConfirmDialogLamToan;
import com.example.numberfindinggame.dialog.ConfirmDialogManChoi;
import com.example.numberfindinggame.helper.MessageHelper;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.LamToan;
import com.example.numberfindinggame.model.MangSong;
import com.example.numberfindinggame.repository.KieuChoiRepository;
import com.example.numberfindinggame.session.SessionManager;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class MapChoiLamToanAdapter extends RecyclerView.Adapter<MapChoiLamToanAdapter.ViewHolder> {

    private Context context;
    private List<LamToan> lamToanList;
    private int mangChoi;

    private List<MangSong> mangSongList;
    private MangSongAdapter mangSongAdapter;
    private String maNguoiDung;

    private KieuChoiRepository kieuChoiRepository;

    private boolean daKetThuc = false;

    private Integer manChoi = 0;

    private Class<?> dichDen;
    private Integer sizeManChoi = -1;


    public MapChoiLamToanAdapter(Context context, List<LamToan> lamToanList, Integer manChoi, Class<?> dichDen, Integer sizeManChoi) {
        this.context = context;
        this.lamToanList = lamToanList;
        mangChoi = 5;
        this.manChoi = manChoi;
        this.dichDen = dichDen;
        this.sizeManChoi = sizeManChoi;

        maNguoiDung = SessionManager.getUserId(context);

        kieuChoiRepository = new KieuChoiRepository();

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_lam_toan, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LamToan lamToan = lamToanList.get(position);

        holder.tvPhepTinh.setText(lamToan.getPhepTinh());
        holder.tvKetQua.setText(lamToan.getKetQua());

        // Nếu đã hoàn thành thì không cho chọn lại
        holder.tvKetQua.setOnClickListener(v -> {

            if (daKetThuc || lamToan.isDaHoanThanh()) {
                return;
            }

            SoundManager.playButton(context);

            new ConfirmDialogLamToan(
                    context,
                    "Câu hỏi " + (position + 1),
                    lamToan.getPhepTinh(),
                    lamToan.getDapAn(),
                    manChoi,
                    dapAn -> {

                        // Kiểm tra đáp án
                        if (dapAn.equals(lamToan.getDapAn())) {

                            // Đáp án đúng
                            lamToan.setKetQua(lamToan.getDapAn());
                            lamToan.setDaHoanThanh(true);

                            int viTri = holder.getBindingAdapterPosition();

                            if (viTri != RecyclerView.NO_POSITION) {
                                notifyItemChanged(viTri);
                            }

                            // Kiểm tra hoàn thành tất cả phép tính
                            kiemTraHoanThanh();

                        } else {

                            mangChoi = mangChoi - 1;
                            mangSongList.clear();
                            for (int i = 0; i < 5; i++) {
                                mangSongList.add(new MangSong(i < mangChoi));
                            }
                            mangSongAdapter.notifyDataSetChanged();

                            if (mangChoi == 0) {
                                daKetThuc = true;
                                menuKetThuc(context, "❌ Rất tiếc!", "\uD83D\uDE22 Bạn đã không hoàn thành màn chơi hiện tại? Hãy chơi lại và cố gắng để đạt kết quả tốt hơn.", 2);
                            }
                        }
                    }
            ).show();
        });


    }


    private void kiemTraHoanThanh() {

        for (LamToan lamToan : lamToanList) {

            if (!lamToan.isDaHoanThanh()) {
                return;
            }
        }

        daKetThuc = true;

        luuKieuChoi();
    }

    private void luuKieuChoi() {
        kieuChoiRepository.luuKieuChoi(
                maNguoiDung,
                LoaiKieuChoi.LAM_TOAN,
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

    private void menuKetThuc(Context context, String title, String message, Integer hanhDong) {

        new ConfirmDialogManChoi(context, title, message, hanhDong, new ConfirmDialogManChoi.ConfirmCallback() {
            @Override
            public void onManChoi() {
                SoundManager.playButton(context);
                Intent intent = new Intent(context, ManChoiLamToanActivity.class);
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
        return lamToanList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvPhepTinh, tvKetQua;
        MaterialCardView cardKetQua;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPhepTinh = itemView.findViewById(R.id.tvPhepTinh);
            tvKetQua = itemView.findViewById(R.id.tvKetQua);

            cardKetQua = itemView.findViewById(R.id.cardKetQua);
        }
    }
}

