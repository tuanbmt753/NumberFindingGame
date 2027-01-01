package com.example.numberfindinggame.adapter.bangxephang;

import static com.example.numberfindinggame.helper.HinhAnhHelper.chuyenByteSangBitMap;
import static com.example.numberfindinggame.helper.HinhAnhHelper.chuyenStringSangByte;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.activity.bangxephang.BangXepHangActivity;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManChoiLamToanActivity;
import com.example.numberfindinggame.activity.manchoi.timminmax.ManChoiTimMinMaxActivity;
import com.example.numberfindinggame.activity.manchoi.timsodacho.ManChoiTimSoDaChoActivity;
import com.example.numberfindinggame.activity.manchoi.timsogiongnhau.ManChoiTimSoGiongNhauActivity;
import com.example.numberfindinggame.constant.LoaiKieuChoi;
import com.example.numberfindinggame.dialog.ConfirmDialogMenu;
import com.example.numberfindinggame.dialog.ConfirmDialogThongTinNguoiDung;
import com.example.numberfindinggame.helper.MessageHelper;
import com.example.numberfindinggame.helper.NetworkHelper;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.ChonKieuChoi;
import com.example.numberfindinggame.model.KieuChoi;
import com.example.numberfindinggame.model.NguoiDung;
import com.example.numberfindinggame.repository.NguoiDungRepository;
import com.example.numberfindinggame.session.SessionManager;
import com.example.numberfindinggame.utils.LoadingDialog;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.List;

public class BangXepHangAdapter extends RecyclerView.Adapter<BangXepHangAdapter.ViewHolder> {

    private Context context;
    private List<KieuChoi> kieuChoiList;

    private String loaiKieuChoi;
    private NguoiDungRepository nguoiDungRepository = new NguoiDungRepository();

    private String maNguoiDung;

    public BangXepHangAdapter(Context context, List<KieuChoi> kieuChoiList, String loaiKieuChoi) {
        this.context = context;
        this.kieuChoiList = kieuChoiList;
        this.loaiKieuChoi = loaiKieuChoi;

        maNguoiDung = SessionManager.getUserId(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_bang_xep_hang, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        KieuChoi kieuChoi = kieuChoiList.get(position);

        holder.tvSTT.setText("" + (position + 1));
        holder.tvMaNguoiDung.setText("Mã người dùng: " + kieuChoi.getMaNguoiDung());
        holder.tvMaNguoiDung.setVisibility(View.GONE);
        holder.tvDiemSo.setText("Tiến trình: " + kieuChoi.getTimMinMax());

        if (loaiKieuChoi.equals(LoaiKieuChoi.TIM_MIN_MAX)) {
            holder.tvDiemSo.setText("Tiến trình: " + kieuChoi.getTimMinMax());
        } else if (loaiKieuChoi.equals(LoaiKieuChoi.LAM_TOAN)) {
            holder.tvDiemSo.setText("Tiến trình: " + kieuChoi.getLamToan());
        } else if (loaiKieuChoi.equals(LoaiKieuChoi.TIM_SO_GIONG_NHAU)) {
            holder.tvDiemSo.setText("Tiến trình: " + kieuChoi.getTimSoGiongNhau());
        } else if (loaiKieuChoi.equals(LoaiKieuChoi.TIM_SO_DA_CHO)) {
            holder.tvDiemSo.setText("Tiến trình: " + kieuChoi.getTimSoDaCho());
        }


        if (maNguoiDung != null && maNguoiDung.equals(kieuChoi.getMaNguoiDung())) {
            holder.linearLayoutBangXepHang.setBackgroundResource(R.drawable.bg_bang_xep_hang2);
        } else {
            holder.linearLayoutBangXepHang.setBackgroundResource(R.drawable.bg_bang_xep_hang);
        }
        layThongTinNguoiDung(kieuChoi.getMaNguoiDung() ,holder.tvTenNguoiDung, holder.imgAvatar);

        holder.linearLayoutBangXepHang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new ConfirmDialogThongTinNguoiDung(context, kieuChoi.getMaNguoiDung()).show();
            }
        });

    }


    @Override
    public int getItemCount() {
        return kieuChoiList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMaNguoiDung, tvTenNguoiDung, tvDiemSo, tvSTT;
        ShapeableImageView imgAvatar;

        LinearLayout linearLayoutBangXepHang;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMaNguoiDung = itemView.findViewById(R.id.tvMaNguoiDung);
            tvTenNguoiDung = itemView.findViewById(R.id.tvTenNguoiDung);
            tvDiemSo = itemView.findViewById(R.id.tvDiemSo);
            tvSTT = itemView.findViewById(R.id.tvSTT);

            imgAvatar = itemView.findViewById(R.id.imgAvatar);

            linearLayoutBangXepHang = itemView.findViewById(R.id.linearLayoutBangXepHang);


        }
    }

    private void layThongTinNguoiDung(String maNguoiDung ,TextView tvTenNguoiDung, ShapeableImageView imgAvatar) {
        if (!NetworkHelper.isConnected(context)) {

            MessageHelper.error(
                    (Activity) context,
                    "Không có kết nối Internet"
            );

            return;
        }

        LoadingDialog loading =
                new LoadingDialog(context);
        loading.setMessage("Đang lấy thông tin người dùng...");
        loading.show();

        nguoiDungRepository.layNguoiDungTheoMa(
                maNguoiDung,
                task -> {

                    if (task.isSuccessful() && task.getResult().exists()) {
                        NguoiDung nguoiDung = task.getResult().getValue(NguoiDung.class);
                        loading.dismiss();

                        tvTenNguoiDung.setText(nguoiDung.getTenNguoiDung());
                        try {
                            if (!nguoiDung.getHinhDaiDien().equals("")) {
                                byte[] byteArrayHinh = chuyenStringSangByte(nguoiDung.getHinhDaiDien());
                                imgAvatar.setImageBitmap(chuyenByteSangBitMap(byteArrayHinh));
                            } else {
                                imgAvatar.setImageResource(R.drawable.avatar_default);
                            }
                        } catch (Exception exception) {
                            imgAvatar.setImageResource(R.drawable.avatar_default);
                        }


                    }
                }
        );
        loading.dismiss();
    }
}

