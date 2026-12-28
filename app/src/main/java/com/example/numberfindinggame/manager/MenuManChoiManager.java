
package com.example.numberfindinggame.manager;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.activity.home.TrangChuActivity;
import com.example.numberfindinggame.activity.manchoi.lamtoan.ManMotActivity;
import com.example.numberfindinggame.constant.IntentKey;
import com.example.numberfindinggame.dialog.ConfirmDialog;
import com.example.numberfindinggame.dialog.ConfirmDialogMenu;
import com.example.numberfindinggame.session.MenuSession;


public class MenuManChoiManager {

    private final Activity activity;

    private TextView txtMenu;
    private TextView txtTrangChu;
    private TextView txtThoat;
    private TextView txtChoiLai;
    private TextView txtMoRongMenu;

    private LinearLayout layoutMenu;
    private LinearLayout linearLayoutChoiLai;

    private MenuSession menuSession;
    private Class<?> dichDen;
    private Integer manChoi;
    private Integer sizeManChoi;

    public MenuManChoiManager(Activity activity, Class<?> dichDen, Integer manChoi) {
        this.activity = activity;
        this.dichDen = dichDen;
        this.manChoi = manChoi;

        setControl();
        setEvent();
    }

    public MenuManChoiManager(Activity activity, Class<?> dichDen, Integer manChoi, Integer sizeManChoi) {
        this.activity = activity;
        this.dichDen = dichDen;
        this.manChoi = manChoi;
        this.sizeManChoi = sizeManChoi;

        setControl();
        setEvent();
    }

    // Ánh xạ giao diện
    private void setControl() {

        txtThoat = activity.findViewById(R.id.txtThoat);
        txtMenu = activity.findViewById(R.id.txtMenu);
        txtTrangChu = activity.findViewById(R.id.txtTrangChu);
        txtChoiLai = activity.findViewById(R.id.txtChoiLai);
        txtMoRongMenu = activity.findViewById(R.id.txtMoRongMenu);

        layoutMenu = activity.findViewById(R.id.layoutMenu);
        linearLayoutChoiLai = activity.findViewById(R.id.linearLayoutChoiLai);
    }

    // Xử lý sự kiện
    private void setEvent() {

        menuSession = new MenuSession(activity);

        // Hiển thị nút chơi lại
        linearLayoutChoiLai.setVisibility(View.VISIBLE);

        // Nút Thoát
        txtThoat.setOnClickListener(view -> {
            SoundManager.playButton(activity);
            chuyenManHinh(dichDen);
        });

        // Nút Menu
        txtMenu.setOnClickListener(view -> {
            SoundManager.playButton(activity);
            new ConfirmDialogMenu(activity, 1).show();
        });

        // Nút Trang chủ
        txtTrangChu.setOnClickListener(view -> {
            SoundManager.playButton(activity);
            chuyenManHinh(TrangChuActivity.class);
        });

        // Nút Chơi lại
        txtChoiLai.setOnClickListener(view -> {
            SoundManager.playButton(activity);
            chuyenManHinh(activity.getClass());
        });

        // Khởi tạo trạng thái menu
        capNhatTrangThaiMenu();

        // Nút mở rộng menu
        txtMoRongMenu.setOnClickListener(view -> {

            SoundManager.playButton(activity);

            boolean menuMo = !menuSession.isMenuMo();

            menuSession.setMenuMo(menuMo);

            capNhatTrangThaiMenu();
        });
    }

    // Chuyển màn hình có xác nhận
    private void chuyenManHinh(Class<?> dichDen) {

        Context context = activity;

        new ConfirmDialog(
                context,
                "⚠️ Xác nhận",
                "Bạn đang trong trận, bạn có muốn thực hiện hành động này không? " +
                        "Thực hiện hành động sau sẽ mất tiến độ chơi hiện tại!",
                new ConfirmDialog.ConfirmCallback() {

                    @Override
                    public void onYes() {

                        SoundManager.playButton(activity);

                        Intent intent = new Intent(activity, dichDen);
                        intent.putExtra(IntentKey.MAN_CHOI, manChoi);
                        intent.putExtra(IntentKey.SIZE_MAN_CHOI, sizeManChoi);

                        activity.startActivity(intent);
                        activity.finish();
                    }

                    @Override
                    public void onNo() {

                    }
                }
        ).show();
    }

    // Cập nhật trạng thái menu
    private void capNhatTrangThaiMenu() {

        if (menuSession.isMenuMo()) {

            layoutMenu.setVisibility(View.VISIBLE);
            txtMoRongMenu.setText("➖");

        } else {

            layoutMenu.setVisibility(View.GONE);
            txtMoRongMenu.setText("➕");
        }
    }

    // Mở menu từ Activity
    public void moMenu() {
        menuSession.setMenuMo(true);
        capNhatTrangThaiMenu();
    }

    // Đóng menu từ Activity
    public void dongMenu() {
        menuSession.setMenuMo(false);
        capNhatTrangThaiMenu();
    }

    // Kiểm tra trạng thái menu
    public boolean isMenuMo() {
        return menuSession.isMenuMo();
    }
}
