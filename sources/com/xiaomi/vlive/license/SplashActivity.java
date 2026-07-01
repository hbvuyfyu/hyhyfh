package com.xiaomi.vlive.license;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public class SplashActivity extends Activity {

    public class DeviceCheckThread extends Thread {
        private Activity activity;

        public DeviceCheckThread(Activity activity) {
            this.activity = activity;
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
        
            if (r1.hasSavedLicense() != false) goto L20;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r8 = this;
                android.app.Activity r0 = r8.activity
                com.xiaomi.vlive.license.LicenseChecker r1 = new com.xiaomi.vlive.license.LicenseChecker
                r1.<init>(r0)
                java.lang.String r2 = r1.doDeviceCheck()
                if (r2 != 0) goto L14
                boolean r3 = r1.hasSavedLicense()
                if (r3 == 0) goto L58
                goto L3a
            L14:
                org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6c
                r3.<init>(r2)     // Catch: java.lang.Exception -> L6c
                java.lang.String r4 = "valid"
                boolean r4 = r3.getBoolean(r4)     // Catch: java.lang.Exception -> L6c
                if (r4 == 0) goto L58
                java.lang.String r4 = "key"
                java.lang.String r4 = r3.optString(r4)     // Catch: java.lang.Exception -> L6c
                java.lang.String r5 = "remaining_ms"
                long r5 = r3.getLong(r5)     // Catch: java.lang.Exception -> L6c
                boolean r3 = com.xiaomi.vlive.license.LicenseNative.verifyResponseJson(r2)     // Catch: java.lang.Exception -> L6c
                if (r3 == 0) goto L58
                r2 = 1000(0x3e8, double:4.94E-321)
                long r5 = r5 / r2
                int r5 = (int) r5     // Catch: java.lang.Exception -> L6c
                r1.saveLicense(r4, r5)     // Catch: java.lang.Exception -> L6c
            L3a:
                android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L44
                java.lang.Class<com.xiaomi.vlive.license.LicenseService> r3 = com.xiaomi.vlive.license.LicenseService.class
                r2.<init>(r0, r3)     // Catch: java.lang.Exception -> L44
                r0.startService(r2)     // Catch: java.lang.Exception -> L44
            L44:
                android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L6c
                java.lang.Class<com.xiaomi.vlive.MainActivity> r3 = com.xiaomi.vlive.MainActivity.class
                r2.<init>(r0, r3)     // Catch: java.lang.Exception -> L6c
                r3 = 268468224(0x10008000, float:2.5342157E-29)
                r2.setFlags(r3)     // Catch: java.lang.Exception -> L6c
                r0.startActivity(r2)     // Catch: java.lang.Exception -> L6c
                r0.finish()     // Catch: java.lang.Exception -> L6c
                return
            L58:
                android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L6c
                java.lang.Class<com.xiaomi.vlive.license.LicenseActivity> r3 = com.xiaomi.vlive.license.LicenseActivity.class
                r2.<init>(r0, r3)     // Catch: java.lang.Exception -> L6c
                r3 = 268468224(0x10008000, float:2.5342157E-29)
                r2.setFlags(r3)     // Catch: java.lang.Exception -> L6c
                r0.startActivity(r2)     // Catch: java.lang.Exception -> L6c
                r0.finish()     // Catch: java.lang.Exception -> L6c
                return
            L6c:
                goto L58
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.vlive.license.SplashActivity.DeviceCheckThread.run():void");
        }
    }

    public class GoRunnable implements Runnable {
        private Activity activity;

        public /* synthetic */ GoRunnable(Activity activity) {
            this.activity = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            new DeviceCheckThread(this.activity).start();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setStatusBarColor(0);
        window.setNavigationBarColor(-12296596);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackground(getDrawable(R.drawable.app_screen_gradient));
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.verifus_logo);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(320, 320));
        TextView textView = new TextView(this);
        textView.setText("VERIFUS 2.0");
        textView.setTextSize(36.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setTypeface((Typeface) null, 1);
        textView.setPadding(0, 40, 0, 0);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("VIRTUAL CAMERA");
        textView2.setTextSize(16.0f);
        textView2.setTextColor(-2130706433);
        textView2.setGravity(17);
        linearLayout.addView(textView2);
        setContentView(linearLayout);
        new Handler(Looper.getMainLooper()).postDelayed(new GoRunnable(this), 1500L);
    }
}
