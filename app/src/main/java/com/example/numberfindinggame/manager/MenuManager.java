
package com.example.numberfindinggame.manager;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.numberfindinggame.R;
import com.example.numberfindinggame.activity.BanBe.BanBeActivity;
import com.example.numberfindinggame.activity.BanBe.LoiMoiKetBanActivity;
import com.example.numberfindinggame.activity.BanBe.ThemBanBeActivity;
import com.example.numberfindinggame.activity.bangxephang.ChonXemXepHangActivity;
import com.example.numberfindinggame.activity.home.TrangChuActivity;
import com.example.numberfindinggame.activity.manchoi.ChonKieuChoiActivity;
import com.example.numberfindinggame.activity.nguoidung.ThongTinNguoiDungActivity;
import com.example.numberfindinggame.constant.ActivityType;
import com.example.numberfindinggame.dialog.ConfirmDialogMenu;
import com.example.numberfindinggame.session.MenuSession;

public class MenuManager {

    private final Activity activity;

    private TextView txtMenu, txtTrangChu, txtThoat, txtMoRongMenu;
    private LinearLayout layoutMenu;

    private MenuSession menuSession;

    private String activityType = ActivityType.TRANG_CHU;

    public MenuManager(Activity activity) {
        this.activity = activity;
        this.activityType = ActivityType.TRANG_CHU;

        setControl();
        setEvent();
    }

    public MenuManager(Activity activity, String activityType) {
        this.activity = activity;
        this.activityType = activityType;

        setControl();
        setEvent();
    }

    private void setControl() {
        layoutMenu = activity.findViewById(R.id.layoutMenu);

        txtMenu = activity.findViewById(R.id.txtMenu);
        txtTrangChu = activity.findViewById(R.id.txtTrangChu);
        txtThoat = activity.findViewById(R.id.txtThoat);
        txtMoRongMenu = activity.findViewById(R.id.txtMoRongMenu);
    }

    private void setEvent() {

        menuSession = new MenuSession(activity);

        // Nút Menu
        txtMenu.setOnClickListener(view -> {
            SoundManager.playButton(activity);
            new ConfirmDialogMenu(activity).show();
        });

        // Nút Trang chủ
        txtTrangChu.setOnClickListener(view -> {
            SoundManager.playButton(activity);
            moTrangChu();
        });

        // Nút Thoát
        txtThoat.setOnClickListener(view -> {
            SoundManager.playButton(activity);
            quayLai();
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

    private void moTrangChu() {
        Intent intent = new Intent(activity, TrangChuActivity.class);
        activity.startActivity(intent);
        activity.finish();
    }

    private void quayLai() {
        if (activityType.equals(ActivityType.THONG_TIN_NGUOI_DUNG)) {
            Intent intent = new Intent(activity, TrangChuActivity.class);
            activity.startActivity(intent);
            activity.finish();
        } else if (activityType.equals(ActivityType.BAN_BE)) {
            Intent intent = new Intent(activity, BanBeActivity.class);
            activity.startActivity(intent);
            activity.finish();
        } else if (activityType.equals(ActivityType.LOI_MOI_KET_BAN)) {
            Intent intent = new Intent(activity, LoiMoiKetBanActivity.class);
            activity.startActivity(intent);
            activity.finish();
        } else if (activityType.equals(ActivityType.THEM_BAN_BE)) {
            Intent intent = new Intent(activity, ThemBanBeActivity.class);
            activity.startActivity(intent);
            activity.finish();
        } else if (activityType.equals(ActivityType.TRANG_CHU)) {
            Intent intent = new Intent(activity, TrangChuActivity.class);
            activity.startActivity(intent);
            activity.finish();
        } else if (activityType.equals(ActivityType.CHON_KIEU_CHOI)) {
            Intent intent = new Intent(activity, ChonKieuChoiActivity.class);
            activity.startActivity(intent);
            activity.finish();
        } else if (activityType.equals(ActivityType.CHON_XEM_BANG_XEP_HANG)) {
            Intent intent = new Intent(activity, ChonXemXepHangActivity.class);
            activity.startActivity(intent);
            activity.finish();
        }
    }

    private void capNhatTrangThaiMenu() {
        if (menuSession.isMenuMo()) {
            layoutMenu.setVisibility(View.VISIBLE);
            txtMoRongMenu.setText("➖");
        } else {
            layoutMenu.setVisibility(View.GONE);
            txtMoRongMenu.setText("➕");
        }
    }

    // Cho phép Activity điều khiển menu bên ngoài
    public void moMenu() {
        menuSession.setMenuMo(true);
        capNhatTrangThaiMenu();
    }

    public void dongMenu() {
        menuSession.setMenuMo(false);
        capNhatTrangThaiMenu();
    }

    public boolean isMenuMo() {
        return menuSession.isMenuMo();
    }
}
