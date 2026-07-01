package com.xiaomi.vlive.license;

import android.app.Activity;
import android.view.View;
import androidx.navigation.fragment.NavHostFragment;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public class InfoBtnClickListener implements View.OnClickListener {
    private Activity activity;

    public InfoBtnClickListener(Activity activity) {
        this.activity = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            NavHostFragment navHostFragmentFindFragmentById = this.activity.getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_activity_main);
            if (navHostFragmentFindFragmentById != null) {
                navHostFragmentFindFragmentById.getNavController().navigate(R.id.navigation_info);
            }
        } catch (Exception unused) {
        }
    }
}
