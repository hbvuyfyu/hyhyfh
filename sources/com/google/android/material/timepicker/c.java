package com.google.android.material.timepicker;

import L.C0001b;
import M.j;
import M.k;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.xver.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class c extends C0001b {
    public final /* synthetic */ ClockFaceView d;

    public c(ClockFaceView clockFaceView) {
        this.d = clockFaceView;
    }

    @Override // L.C0001b
    public final void d(View view, k kVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f307a;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f405a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.d.f2066x.get(iIntValue - 1));
        }
        kVar.h(j.a(view.isSelected(), 0, 1, iIntValue, 1));
        accessibilityNodeInfo.setClickable(true);
        kVar.b(M.f.f395e);
    }

    @Override // L.C0001b
    public final boolean g(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.g(view, i, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.d;
        view.getHitRect(clockFaceView.f2063u);
        float fCenterX = clockFaceView.f2063u.centerX();
        float fCenterY = clockFaceView.f2063u.centerY();
        clockFaceView.f2062t.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
        clockFaceView.f2062t.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
        return true;
    }
}
