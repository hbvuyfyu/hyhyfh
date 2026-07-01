package com.xiaomi.vlive.license;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public class LicenseStatusUpdater {
    private static void openLicenseExpired(Activity activity) {
        if (activity instanceof LicenseActivity) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LicenseActivity.class);
        intent.putExtra("key_expired", true);
        intent.setFlags(268468224);
        activity.startActivity(intent);
        activity.finish();
    }

    public static void update(Activity activity) {
        try {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("license_prefs", 0);
            long j2 = sharedPreferences.getLong("expires_at_millis", 0L);
            if (j2 != 0) {
                String string = sharedPreferences.getString("license_key", "");
                long jCurrentTimeMillis = j2 - System.currentTimeMillis();
                if (jCurrentTimeMillis <= 0) {
                    String str = "License expired\nKey: " + string;
                    View viewFindViewById = activity.findViewById(R.id.expiration_time);
                    if (viewFindViewById != null) {
                        TextView textView = (TextView) viewFindViewById;
                        textView.setText(str);
                        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                        View viewFindViewById2 = activity.findViewById(R.id.license_status_dot_view);
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(8);
                        }
                        textView.setTypeface((Typeface) null, 1);
                        textView.setTextColor(-1);
                    }
                    openLicenseExpired(activity);
                    return;
                }
                long j3 = jCurrentTimeMillis / 86400000;
                long j4 = jCurrentTimeMillis - (j3 * 86400000);
                long j5 = j4 / 3600000;
                int i = (int) j3;
                String str2 = "License: " + i + "d " + ((int) j5) + "h " + ((int) ((j4 - (j5 * 3600000)) / 60000)) + "min\nKey: " + string;
                View viewFindViewById3 = activity.findViewById(R.id.expiration_time);
                if (viewFindViewById3 != null) {
                    TextView textView2 = (TextView) viewFindViewById3;
                    textView2.setText(str2);
                    textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                    View viewFindViewById4 = activity.findViewById(R.id.license_status_dot_view);
                    if (viewFindViewById4 != null) {
                        if (i > 0) {
                            viewFindViewById4.setVisibility(0);
                        } else {
                            viewFindViewById4.setVisibility(8);
                        }
                    }
                    textView2.setTypeface((Typeface) null, 1);
                    textView2.setTextColor(-1);
                }
            }
        } catch (Exception unused) {
        }
    }
}
