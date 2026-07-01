package com.xiaomi.vlive.license;

import android.app.Activity;
import android.view.View;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public class SwitchToCameraRunnable implements Runnable {
    private Activity activity;

    public SwitchToCameraRunnable(Activity activity) {
        this.activity = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ClientIntegrityGate.passes(this.activity)) {
            return;
        }
        try {
            View viewFindViewById = this.activity.findViewById(R.id.nav_view);
            if (viewFindViewById != null) {
                ((BottomNavigationView) viewFindViewById).setSelectedItemId(R.id.navigation_controller);
            }
        } catch (Exception unused) {
        }
    }
}
