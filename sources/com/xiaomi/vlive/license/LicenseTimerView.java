package com.xiaomi.vlive.license;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class LicenseTimerView {
    private Activity activity;
    private Handler handler;
    private boolean running;
    private Runnable updater;

    public class Updater implements Runnable {
        private LicenseTimerView parent;

        public Updater(LicenseTimerView licenseTimerView) {
            this.parent = licenseTimerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.parent.update();
        }
    }

    public static void addTimerTo(Activity activity) {
        LicenseTimerView licenseTimerView = new LicenseTimerView();
        licenseTimerView.activity = activity;
        Handler handler = new Handler(Looper.getMainLooper());
        licenseTimerView.handler = handler;
        licenseTimerView.running = true;
        Updater updater = new Updater(licenseTimerView);
        licenseTimerView.updater = updater;
        handler.postDelayed(updater, 2000L);
        handler.postDelayed(new Updater(licenseTimerView), 5000L);
        handler.postDelayed(new Updater(licenseTimerView), 10000L);
    }

    public void update() {
        if (this.running) {
            LicenseStatusUpdater.update(this.activity);
        }
    }
}
