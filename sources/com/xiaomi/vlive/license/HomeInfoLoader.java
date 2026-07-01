package com.xiaomi.vlive.license;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import com.xver.app.R;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HomeInfoLoader {

    public class DelayedUpdate implements Runnable {
        private Activity activity;

        public DelayedUpdate(Activity activity) {
            this.activity = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            LicenseStatusUpdater.update(this.activity);
        }
    }

    public class LoadThread extends Thread {
        private Activity activity;

        public LoadThread(Activity activity) {
            this.activity = activity;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String strDoHttpGet = LicenseChecker.doHttpGet(LicenseChecker.getServerUrl() + "/api/content/ENversion/home?lang=en");
            if (strDoHttpGet != null) {
                try {
                    JSONObject jSONObject = new JSONObject(strDoHttpGet);
                    Activity activity = this.activity;
                    activity.runOnUiThread(new UpdateUI(activity, "", "", jSONObject.optString("info_heading"), jSONObject.optString("info_text")));
                } catch (Exception unused) {
                }
            }
        }
    }

    public class UpdateUI implements Runnable {
        private Activity activity;
        private String heading;
        private String subtitle;
        private String text;
        private String title;

        public UpdateUI(Activity activity, String str, String str2, String str3, String str4) {
            this.activity = activity;
            this.title = str;
            this.subtitle = str2;
            this.heading = str3;
            this.text = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Activity activity = this.activity;
            TextView textView = (TextView) activity.findViewById(R.id.textView);
            if (textView != null && this.title.length() != 0) {
                textView.setText(this.title);
            }
            TextView textView2 = (TextView) activity.findViewById(R.id.contact);
            if (textView2 != null && this.subtitle.length() != 0) {
                textView2.setText(this.subtitle);
            }
            TextView textView3 = (TextView) activity.findViewById(R.id.textView3);
            if (textView3 != null && this.heading.length() != 0) {
                textView3.setText(this.heading);
            }
            if (((TextView) activity.findViewById(R.id.notice)) == null || this.text.length() == 0) {
                return;
            }
            ((TextView) this.activity.findViewById(R.id.notice)).setText(this.text.replace("\\n", "\n"));
        }
    }

    public static void load(Activity activity) {
        LicenseStatusUpdater.update(activity);
        new Handler(Looper.getMainLooper()).postDelayed(new DelayedUpdate(activity), 500L);
        new LoadThread(activity).start();
    }
}
