package com.xiaomi.vlive.license;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.xiaomi.vlive.MainActivity;
import com.xver.app.R;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LicenseActivity extends Activity {
    public Button btnActivate;
    public LicenseChecker checker;
    public Handler handler;
    public EditText inputKey;
    public ProgressBar progressBar;
    public TextView statusText;

    public class ActivateTask extends Thread {
        public LicenseActivity activity;
        public String key;

        public ActivateTask(LicenseActivity licenseActivity, String str) {
            this.activity = licenseActivity;
            this.key = str;
        }

        private void postResult(boolean z2, int i, String str) {
            LicenseActivity licenseActivity = this.activity;
            licenseActivity.handler.post(new ResultRunnable(licenseActivity, z2, i, str));
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r10 = this;
                java.lang.String r0 = com.xiaomi.vlive.license.LicenseChecker.getServerUrl()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "/api/verify"
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                com.xiaomi.vlive.license.LicenseActivity r1 = r10.activity
                com.xiaomi.vlive.license.LicenseChecker r1 = r1.checker
                java.lang.String r1 = r1.getDeviceId()
                java.lang.String r9 = android.os.Build.MODEL
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "{\"key\":\""
                r2.<init>(r3)
                java.lang.String r3 = r10.key
                r2.append(r3)
                java.lang.String r3 = "\",\"device_hash\":\""
                r2.append(r3)
                r2.append(r1)
                java.lang.String r3 = "\",\"device_model\":\""
                r2.append(r3)
                r2.append(r9)
                java.lang.String r3 = "\"}"
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                java.lang.String r3 = com.xiaomi.vlive.license.LicenseChecker.doHttpPost(r0, r2)
                if (r3 != 0) goto L4f
                java.lang.String r4 = "No server connection"
                r5 = 0
                r6 = 0
                r10.postResult(r5, r6, r4)
                return
            L4f:
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lac
                r4.<init>(r3)     // Catch: java.lang.Exception -> Lac
                java.lang.String r5 = "valid"
                boolean r6 = r4.has(r5)     // Catch: java.lang.Exception -> Lac
                if (r6 == 0) goto L97
                boolean r6 = r4.getBoolean(r5)     // Catch: java.lang.Exception -> Lac
                if (r6 == 0) goto L8a
                java.lang.String r5 = "remaining_ms"
                long r5 = r4.getLong(r5)     // Catch: java.lang.Exception -> Lac
                boolean r8 = com.xiaomi.vlive.license.LicenseNative.verifyResponseJson(r3)     // Catch: java.lang.Exception -> Lac
                if (r8 != 0) goto L76
                java.lang.String r5 = "Signature verification error"
                r6 = 0
                r7 = 0
                r10.postResult(r6, r7, r5)     // Catch: java.lang.Exception -> Lac
                return
            L76:
                r7 = 1000(0x3e8, double:4.94E-321)
                long r5 = r5 / r7
                int r5 = (int) r5     // Catch: java.lang.Exception -> Lac
                com.xiaomi.vlive.license.LicenseActivity r6 = r10.activity     // Catch: java.lang.Exception -> Lac
                com.xiaomi.vlive.license.LicenseChecker r6 = r6.checker     // Catch: java.lang.Exception -> Lac
                java.lang.String r7 = r10.key     // Catch: java.lang.Exception -> Lac
                r6.saveLicense(r7, r5)     // Catch: java.lang.Exception -> Lac
                r6 = 1
                java.lang.String r7 = ""
                r10.postResult(r6, r5, r7)     // Catch: java.lang.Exception -> Lac
                return
            L8a:
                java.lang.String r5 = "error"
                boolean r6 = r4.has(r5)     // Catch: java.lang.Exception -> Lac
                if (r6 == 0) goto La4
                java.lang.String r5 = r4.getString(r5)     // Catch: java.lang.Exception -> Lac
                goto La6
            L97:
                java.lang.String r5 = "error"
                boolean r6 = r4.has(r5)     // Catch: java.lang.Exception -> Lac
                if (r6 == 0) goto La4
                java.lang.String r5 = r4.getString(r5)     // Catch: java.lang.Exception -> Lac
                goto La6
            La4:
                java.lang.String r5 = "Invalid key"
            La6:
                r6 = 0
                r7 = 0
                r10.postResult(r6, r7, r5)     // Catch: java.lang.Exception -> Lac
                return
            Lac:
                java.lang.String r4 = "Invalid key"
                r5 = 0
                r6 = 0
                r10.postResult(r5, r6, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.vlive.license.LicenseActivity.ActivateTask.run():void");
        }
    }

    public class ClickListener implements View.OnClickListener {
        private LicenseActivity activity;

        public ClickListener(LicenseActivity licenseActivity) {
            this.activity = licenseActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.activity.onActivateClicked();
        }
    }

    public class GoToMainRunnable implements Runnable {
        private LicenseActivity activity;

        public GoToMainRunnable(LicenseActivity licenseActivity) {
            this.activity = licenseActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.activity.goToMain();
        }
    }

    public class LinkClickListener implements View.OnClickListener {
        private LicenseActivity activity;

        public LinkClickListener(LicenseActivity licenseActivity) {
            this.activity = licenseActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                this.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/VerifusKeybot")));
            } catch (Exception unused) {
            }
        }
    }

    public class ResultRunnable implements Runnable {
        public LicenseActivity activity;
        public String errorMessage;
        public int remainingSeconds;
        public boolean success;

        public ResultRunnable(LicenseActivity licenseActivity, boolean z2, int i, String str) {
            this.activity = licenseActivity;
            this.success = z2;
            this.remainingSeconds = i;
            this.errorMessage = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.activity.onResult(this.success, this.remainingSeconds, this.errorMessage);
        }
    }

    public class SilentDeviceCheckThread extends Thread {
        private LicenseActivity activity;

        public SilentDeviceCheckThread(LicenseActivity licenseActivity) {
            this.activity = licenseActivity;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            LicenseActivity licenseActivity = this.activity;
            LicenseChecker licenseChecker = licenseActivity.checker;
            String strDoDeviceCheck = licenseChecker.doDeviceCheck();
            if (strDoDeviceCheck == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strDoDeviceCheck);
                if (jSONObject.getBoolean("valid") && LicenseNative.verifyResponseJson(strDoDeviceCheck)) {
                    licenseChecker.saveLicense(jSONObject.optString("key"), (int) (jSONObject.getLong("remaining_ms") / 1000));
                    licenseActivity.runOnUiThread(new GoToMainRunnable(licenseActivity));
                }
            } catch (Exception unused) {
            }
        }
    }

    public class SupportClickListener implements View.OnClickListener {
        private LicenseActivity activity;

        public SupportClickListener(LicenseActivity licenseActivity) {
            this.activity = licenseActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                this.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/VerifusSup")));
            } catch (Exception unused) {
            }
        }
    }

    private void buildUI() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, 0, 0, 0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.verifus_logo);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(390, 390);
        imageView.setTranslationY(getResources().getDisplayMetrics().density * (-91.8f));
        linearLayout.addView(imageView, layoutParams);
        TextView textView = new TextView(this);
        textView.setText("VERIFUS 2.0");
        textView.setTextSize(29.9f);
        textView.setTextColor(-1);
        textView.setTypeface((Typeface) null, 1);
        textView.setGravity(17);
        textView.setTranslationY(getResources().getDisplayMetrics().density * (-91.8f));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("VIRTUAL CAMERA");
        textView2.setTextSize(14.3f);
        textView2.setTextColor(-2130706433);
        textView2.setGravity(17);
        textView2.setTranslationY(getResources().getDisplayMetrics().density * (-91.8f));
        linearLayout.addView(textView2);
        View view = new View(this);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 16);
        view.setTranslationY(getResources().getDisplayMetrics().density * (-70.0f));
        linearLayout.addView(view, layoutParams2);
        TextView textView3 = new TextView(this);
        textView3.setText("License Activation");
        textView3.setTextSize(15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        textView3.setTranslationY(getResources().getDisplayMetrics().density * (-70.0f));
        linearLayout.addView(textView3);
        View view2 = new View(this);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 12);
        view2.setTranslationY(getResources().getDisplayMetrics().density * (-70.0f));
        linearLayout.addView(view2, layoutParams3);
        TextView textView4 = new TextView(this);
        this.statusText = textView4;
        textView4.setTextSize(16.0f);
        textView4.setGravity(17);
        textView4.setVisibility(8);
        textView4.setTranslationY(getResources().getDisplayMetrics().density * (-70.0f));
        linearLayout.addView(textView4);
        EditText editText = new EditText(this);
        this.inputKey = editText;
        editText.setHint("Enter license key");
        editText.setTextSize(18.0f);
        editText.setTextColor(-1);
        editText.setHintTextColor(-2130706433);
        editText.setGravity(17);
        editText.setSingleLine(true);
        editText.setCursorVisible(true);
        editText.requestFocus();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(8.0f);
        gradientDrawable.setStroke(3, -1325400065);
        editText.setBackground(gradientDrawable);
        editText.setPadding(24, 16, 24, 16);
        int i = (int) (getResources().getDisplayMetrics().widthPixels * 0.152125f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(i, 0, i, 0);
        editText.setTranslationY(getResources().getDisplayMetrics().density * (-70.0f));
        linearLayout.addView(editText, layoutParams4);
        View view3 = new View(this);
        ViewGroup.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 32);
        view3.setTranslationY(getResources().getDisplayMetrics().density * (-70.0f));
        linearLayout.addView(view3, layoutParams5);
        Button button = new Button(this);
        this.btnActivate = button;
        button.setText("ACTIVATE");
        button.setTextColor(-12954280);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(24.0f);
        button.setBackground(gradientDrawable2);
        button.setOnClickListener(new ClickListener(this));
        button.setTextSize(12.0f);
        int i2 = (int) (getResources().getDisplayMetrics().widthPixels * 0.152125f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.setMargins(i2, 0, i2, 0);
        button.setTranslationY(getResources().getDisplayMetrics().density * (-70.0f));
        linearLayout.addView(button, layoutParams6);
        ProgressBar progressBar = new ProgressBar(this);
        this.progressBar = progressBar;
        progressBar.setVisibility(8);
        linearLayout.addView(progressBar);
        linearLayout.addView(new View(this), new LinearLayout.LayoutParams(-1, 48));
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setBackground(getDrawable(R.drawable.app_screen_gradient));
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2, 17);
        layoutParams7.setMargins(0, 0, 0, 80);
        frameLayout.addView(linearLayout, layoutParams7);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.license_need_help, (ViewGroup) null, false);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, -2, 81);
        int i3 = (int) (getResources().getDisplayMetrics().widthPixels * 0.152125f);
        layoutParams8.setMargins(i3, 0, i3, 280);
        viewInflate.setLayoutParams(layoutParams8);
        frameLayout.addView(viewInflate);
        viewInflate.findViewById(R.id.license_card_purchase).setOnClickListener(new LinkClickListener(this));
        viewInflate.findViewById(R.id.license_card_support).setOnClickListener(new SupportClickListener(this));
        TextView textView5 = new TextView(this);
        textView5.setText("VERIFUS 2.0 Virtual camera");
        textView5.setTextSize(12.0f);
        textView5.setTextColor(-2130706433);
        textView5.setGravity(17);
        textView5.setPadding(48, 48, 48, 48);
        frameLayout.addView(textView5, new FrameLayout.LayoutParams(-1, -2, 81));
        setContentView(frameLayout);
    }

    private void goToMain() {
        try {
            startService(new Intent(this, (Class<?>) LicenseService.class));
        } catch (Exception unused) {
        }
        try {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.setFlags(268468224);
            startActivity(intent);
        } catch (Exception unused2) {
        }
        finish();
    }

    private void showStatus(String str, int i) {
        TextView textView = this.statusText;
        textView.setText(str);
        textView.setTextColor(i);
        textView.setVisibility(0);
    }

    public void onActivateClicked() {
        String strTrim = this.inputKey.getText().toString().trim();
        if (strTrim.isEmpty()) {
            showStatus("Enter key", -65536);
            return;
        }
        this.progressBar.setVisibility(0);
        this.btnActivate.setEnabled(false);
        this.inputKey.setEnabled(false);
        new ActivateTask(this, strTrim).start();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.handler = new Handler(Looper.getMainLooper());
        LicenseChecker licenseChecker = new LicenseChecker(this);
        this.checker = licenseChecker;
        boolean booleanExtra = getIntent().getBooleanExtra("key_expired", false) | licenseChecker.isLicenseTimeExpired();
        if (!booleanExtra && licenseChecker.hasSavedLicense()) {
            goToMain();
            return;
        }
        buildUI();
        if (!booleanExtra) {
            new SilentDeviceCheckThread(this).start();
            return;
        }
        TextView textView = this.statusText;
        textView.setText("License expired. Enter a new key.");
        textView.setTextColor(-65536);
        textView.setVisibility(0);
    }

    public void onResult(boolean z2, int i, String str) {
        this.progressBar.setVisibility(8);
        this.btnActivate.setEnabled(true);
        this.inputKey.setEnabled(true);
        if (z2) {
            goToMain();
        } else {
            showStatus(str, -65536);
        }
    }
}
