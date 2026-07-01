package com.xiaomi.vlive.license;

import android.app.Activity;
import android.content.Intent;
import android.widget.Toast;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class StartupKeyChecker {

    public class CheckThread extends Thread {
        private Activity activity;

        public CheckThread(Activity activity) {
            this.activity = activity;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Activity activity = this.activity;
            if (ClientIntegrityGate.passes(activity)) {
                new LicenseChecker(activity).clearLicense();
                Intent intent = new Intent(activity, (Class<?>) LicenseActivity.class);
                intent.setFlags(268468224);
                activity.startActivity(intent);
                activity.finish();
                return;
            }
            LicenseChecker licenseChecker = new LicenseChecker(activity);
            String savedKey = licenseChecker.getSavedKey();
            if (savedKey != null) {
                String strDoHttpPost = LicenseChecker.doHttpPost(LicenseChecker.getServerUrl() + "/api/check", "{\"key\":\"" + savedKey + "\",\"device_hash\":\"" + licenseChecker.getDeviceId() + "\"}");
                if (strDoHttpPost != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(strDoHttpPost);
                        if (jSONObject.has("valid") && jSONObject.getBoolean("valid") && jSONObject.has("remaining_ms")) {
                            long j2 = jSONObject.getLong("remaining_ms");
                            if (LicenseNative.verifyResponseJson(strDoHttpPost)) {
                                licenseChecker.saveLicense(savedKey, (int) (j2 / 1000));
                                return;
                            }
                            licenseChecker.clearLicense();
                        } else {
                            licenseChecker.clearLicense();
                        }
                    } catch (Exception unused) {
                    }
                }
                if (licenseChecker.hasSavedLicense()) {
                    return;
                }
                Activity activity2 = this.activity;
                activity2.runOnUiThread(new ToastRunnable(activity2));
                try {
                    Thread.sleep(1000L);
                } catch (Exception unused2) {
                }
                Activity activity3 = this.activity;
                Intent intent2 = new Intent(activity3, (Class<?>) LicenseActivity.class);
                intent2.setFlags(268468224);
                activity3.startActivity(intent2);
                activity3.finish();
                return;
            }
            Activity activity4 = this.activity;
            Intent intent3 = new Intent(activity4, (Class<?>) LicenseActivity.class);
            intent3.setFlags(268468224);
            activity4.startActivity(intent3);
            activity4.finish();
        }
    }

    public class ToastRunnable implements Runnable {
        private Activity activity;

        public ToastRunnable(Activity activity) {
            this.activity = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.activity, "Cannot connect to server. Check your connection", 1).show();
        }
    }

    public static void check(Activity activity) {
        new CheckThread(activity).start();
    }
}
