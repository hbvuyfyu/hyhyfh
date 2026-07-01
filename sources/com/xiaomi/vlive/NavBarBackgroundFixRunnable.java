package com.xiaomi.vlive;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public class NavBarBackgroundFixRunnable implements Runnable {
    private final BottomNavigationView bar;

    public NavBarBackgroundFixRunnable(BottomNavigationView bottomNavigationView) {
        this.bar = bottomNavigationView;
    }

    private static void stripBgDeep(View view) {
        if (view != null) {
            view.setBackground(null);
            view.setBackgroundTintList(null);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    stripBgDeep(viewGroup.getChildAt(i));
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        BottomNavigationView bottomNavigationView = this.bar;
        if (bottomNavigationView != null) {
            bottomNavigationView.setElevation(0);
            bottomNavigationView.setBackgroundResource(R.drawable.nav_bg);
            bottomNavigationView.setBackgroundTintList(null);
            bottomNavigationView.setForeground(null);
            bottomNavigationView.setClipToOutline(true);
            bottomNavigationView.setStateListAnimator(null);
            int childCount = bottomNavigationView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = bottomNavigationView.getChildAt(i);
                if (childAt != null) {
                    stripBgDeep(childAt);
                }
            }
        }
    }
}
