
package com.example.numberfindinggame.manager;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.numberfindinggame.helper.GlitchView;
import com.example.numberfindinggame.helper.HieuUngGlitchLayout;
import com.example.numberfindinggame.helper.HieuUngHelper;
import com.example.numberfindinggame.session.HieuUngSession;
import com.example.numberfindinggame.session.NhacHieuUngNenSession;


public class HieuUngLogoManager {

    private final Activity activity;

    private final ConstraintLayout layoutLogo;
    private final HieuUngGlitchLayout layoutGlitch;
    private final GlitchView viewNhieu;

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    private HieuUngSession hieuUngSession;
    private NhacHieuUngNenSession nhacHieuUngNenSession;

    private int hieuUng = 4;

    private boolean daHuy = false;

    private boolean dangTamDung = false;
    private boolean daKhoiTao = false;
    private Integer lapLai = 7000; //Lặp lại sau 7 giây

    public HieuUngLogoManager(
            Activity activity,
            ConstraintLayout layoutLogo,
            HieuUngGlitchLayout layoutGlitch,
            GlitchView viewNhieu
    ) {

        this.activity = activity;
        this.layoutLogo = layoutLogo;
        this.layoutGlitch = layoutGlitch;
        this.viewNhieu = viewNhieu;

        hieuUngSession = new HieuUngSession(activity);

        nhacHieuUngNenSession =
                new NhacHieuUngNenSession(activity);
    }

    public void setLapLai(Integer lapLai) {
        this.lapLai = lapLai;
    }

    // Khởi tạo hiệu ứng
    public void khoiTao() {

        if (daHuy || daKhoiTao) {
            return;
        }

        daKhoiTao = true;

        if (!hieuUngSession.isHieuUngExists()) {
            hieuUngSession.setHieuUng(4);
        }

        hieuUng = hieuUngSession.getHieuUng();

        if (hieuUng == 3 || hieuUng == 4 || hieuUng == 1) {
            handler.postDelayed(glitchRunnable, 300);
        }
    }

    // Runnable xử lý hiệu ứng
    private final Runnable glitchRunnable = new Runnable() {

        @Override
        public void run() {
            hieuUng = hieuUngSession.getHieuUng();

            if (daHuy || dangTamDung
                    || activity.isFinishing()
                    || activity.isDestroyed()) {
                return;
            }

            if (hieuUng == 3) {

                // Hiệu ứng 3
                viewNhieu.setVisibility(View.VISIBLE);

                layoutLogo.setAlpha(0f);

                HieuUngHelper.hieuUngGlitch(layoutLogo);

                viewNhieu.startGlitch(900);

            } else if (hieuUng == 4) {

                // Hiệu ứng 4
                viewNhieu.setVisibility(View.GONE);

                layoutGlitch.batDauGlitch(900);

            }

            // Phát âm thanh nếu được bật
            if (nhacHieuUngNenSession.isNhacHieuUng()) {

                SoundManager.playElectric(activity);

            }

            // Lặp lại sau 7 giây
            if (hieuUng == 3 || hieuUng == 4 || hieuUng == 1) {

                handler.postDelayed(this, lapLai);

            }
        }
    };

    // Dừng hiệu ứng
    public void dungHieuUng() {

        daHuy = true;

        handler.removeCallbacks(glitchRunnable);
    }

    // Lấy hiệu ứng hiện tại
    public int getHieuUng() {
        return hieuUng;
    }

    // Tạm dừng hiệu ứng
    public void tamDung() {

        dangTamDung = true;

        handler.removeCallbacks(glitchRunnable);
    }


    // Tiếp tục hiệu ứng
    public void tiepTuc() {

        if (daHuy || !daKhoiTao || !dangTamDung) {
            return;
        }

        dangTamDung = false;

        if (hieuUng == 3 || hieuUng == 4 || hieuUng == 1) {
            handler.postDelayed(glitchRunnable, 300);
        }
    }
}
