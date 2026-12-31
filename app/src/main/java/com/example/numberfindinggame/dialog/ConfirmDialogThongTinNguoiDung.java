package com.example.numberfindinggame.dialog;

import static com.example.numberfindinggame.helper.HinhAnhHelper.chuyenByteSangBitMap;
import static com.example.numberfindinggame.helper.HinhAnhHelper.chuyenStringSangByte;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.activity.BanBe.BanBeActivity;
import com.example.numberfindinggame.activity.home.TrangChuActivity;
import com.example.numberfindinggame.activity.manchoi.timminmax.ManChoiTimMinMaxActivity;
import com.example.numberfindinggame.activity.nguoidung.ThongTinNguoiDungActivity;
import com.example.numberfindinggame.activity.setting.SettingActivity;
import com.example.numberfindinggame.constant.ActivityType;
import com.example.numberfindinggame.helper.MessageHelper;
import com.example.numberfindinggame.helper.NetworkHelper;
import com.example.numberfindinggame.manager.SoundManager;
import com.example.numberfindinggame.model.NguoiDung;
import com.example.numberfindinggame.repository.BanBeRepository;
import com.example.numberfindinggame.repository.NguoiDungRepository;
import com.example.numberfindinggame.repository.XemChatRepository;
import com.example.numberfindinggame.session.NhacNenDongSession;
import com.example.numberfindinggame.session.SessionManager;
import com.example.numberfindinggame.utils.DateUtils;
import com.example.numberfindinggame.utils.LoadingDialog;
import com.google.android.material.card.MaterialCardView;

public class ConfirmDialogThongTinNguoiDung {

    private final Dialog dialog;
    private Context context;

    private ExoPlayer exoPlayer;
    private PlayerView playerView;
    private ImageView imgAvatar, imgHinhNen;
    private NguoiDungRepository nguoiDungRepository = new NguoiDungRepository();
    private byte[] byteArrayHinh = new byte[0];
    private String maNguoiDung;
    private TextView txtTenNguoiDung, txtThoat;
    private NhacNenDongSession nhacNenDongSession;

    private TextView txtMaNguoiDung, txtEmail, txtUsername, txtNgayTao;

    public ConfirmDialogThongTinNguoiDung(
            Context context,
            String maNguoiDung
    ) {

        dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(
                R.layout.layout_dialog_confirm_thong_tin_nguoi_dung
        );

        dialog.setCancelable(false);
        this.context = context;
        this.maNguoiDung = maNguoiDung;


        setControl();
        setEvent();

    }


    private void setEvent() {
        //maNguoiDung = SessionManager.getUserId(context);
        nhacNenDongSession = new NhacNenDongSession(context);
        exoPlayer = new ExoPlayer.Builder(context).build();
        playerView.setPlayer(exoPlayer);

        layThongTinNguoiDung();

        txtThoat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SoundManager.playButton(context);
                dismiss();
            }
        });

    }

    private void layThongTinNguoiDung() {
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
                        txtTenNguoiDung
                                .setText("" + nguoiDung.getTenNguoiDung());
                        txtMaNguoiDung
                                .setText("\uD83C\uDD94 ID: " + nguoiDung.getMaNguoiDung());
                        txtEmail
                                .setText("✉\uFE0F Email: " + nguoiDung.getEmail());
                        txtUsername
                                .setText("\uD83D\uDC64 Username: " + nguoiDung.getTenNguoiDung());
                        txtNgayTao
                                .setText("\uD83D\uDCC5 Ngày tạo: " + DateUtils.format(nguoiDung.getNgayTao()));

                        try {

                            if (!nguoiDung.getHinhDaiDien().isEmpty()) {
                                byteArrayHinh = chuyenStringSangByte(nguoiDung.getHinhDaiDien());
                                imgAvatar.setImageBitmap(chuyenByteSangBitMap(byteArrayHinh));
                            } else {
                                imgAvatar.setImageResource(R.drawable.avatar_default);
                            }

                        } catch (Exception exception) {
                            imgAvatar.setImageResource(R.drawable.avatar_default);
                        }

                        if (isInteger(nguoiDung.getHinhNen()) == false) {

                            getPlayableVideoUrl(nguoiDung.getHinhNen(), nguoiDung);


                        } else {

                            phatVideoNen(Integer.parseInt(nguoiDung.getHinhNen()));
                            imgHinhNen.setVisibility(View.GONE);
                            playerView.setVisibility(View.VISIBLE);
                        }

                        loading.dismiss();


                    }
                }
        );
    }


    private void phatVideoNen(int redID) {

        Uri uri = Uri.parse(
                "android.resource://"
                        + context.getPackageName()
                        + "/"
                        + redID);

        MediaItem mediaItem =
                MediaItem.fromUri(uri);

        exoPlayer.setMediaItem(mediaItem);

        // lặp vô hạn
        exoPlayer.setRepeatMode(Player.REPEAT_MODE_ALL);

        // tắt tiếng nếu muốn
        // Lấy âm lượng đã lưu
        int amLuong = nhacNenDongSession.getAmLuong();
        float volume = amLuong / 100f;
        exoPlayer.setVolume(volume);

        exoPlayer.prepare();

        exoPlayer.play();
    }

    private void getPlayableVideoUrl(String url, NguoiDung nguoiDung) {
        String oldPrefix =
                "https://res.cloudinary.com/dpacjldtr/video/upload";

        String newPrefix =
                "https://res.cloudinary.com/dpacjldtr/video/upload/f_mp4";

        if (url != null && url.startsWith(oldPrefix)) {

            imgHinhNen.setVisibility(View.GONE);
            playerView.setVisibility(View.VISIBLE);

            String videoUrl = url.replaceFirst(
                    oldPrefix,
                    newPrefix
            );

            MediaItem mediaItem =
                    MediaItem.fromUri(
                            videoUrl
                    );

            exoPlayer.setMediaItem(
                    mediaItem
            );
            // lặp vô hạn
            exoPlayer.setRepeatMode(Player.REPEAT_MODE_ALL);

//            // tắt tiếng nếu muốn
//            exoPlayer.setVolume(0f);

            exoPlayer.prepare();

            exoPlayer.play();

        } else {
            try {

                if (!nguoiDung.getHinhNen().isEmpty()) {
                    byteArrayHinh = chuyenStringSangByte(nguoiDung.getHinhNen());
                    imgHinhNen.setImageBitmap(chuyenByteSangBitMap(byteArrayHinh));
                } else {
                    imgHinhNen.setImageResource(R.drawable.background_profile);
                }

            } catch (Exception exception) {
                imgHinhNen.setImageResource(R.drawable.background_profile);
            }

            imgHinhNen.setVisibility(View.VISIBLE);
            playerView.setVisibility(View.GONE);
        }


    }

    private void setControl() {
        imgAvatar = dialog.findViewById(R.id.imgAvatar);
        imgHinhNen = dialog.findViewById(R.id.imgHinhNen);

        playerView = dialog.findViewById(R.id.playerView);

        txtTenNguoiDung = dialog.findViewById(R.id.txtTenNguoiDung);
        txtThoat = dialog.findViewById(R.id.txtThoat);

        txtMaNguoiDung = dialog.findViewById(R.id.txtMaNguoiDung);
        txtEmail = dialog.findViewById(R.id.txtEmail);
        txtUsername = dialog.findViewById(R.id.txtUsername);
        txtNgayTao = dialog.findViewById(R.id.txtNgayTao);

    }

    public static boolean isInteger(String s) {

        if (s == null || s.trim().isEmpty()) {

            return false;

        }

        try {

            Integer.parseInt(s);

            return true;

        } catch (NumberFormatException e) {

            return false;

        }

    }


    public void show() {

        dialog.show();

        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            );
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }

    }


    private void releasePlayer() {

        if (exoPlayer != null) {

            exoPlayer.stop();
            exoPlayer.release();
            exoPlayer = null;
        }

        if (playerView != null) {
            playerView.setPlayer(null);
        }
    }

    public void dismiss() {

        releasePlayer();

        dialog.dismiss();
    }

}