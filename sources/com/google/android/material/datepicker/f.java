package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;
import n0.H;

/* JADX INFO: loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f1878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f1879c;

    public /* synthetic */ f(j jVar, r rVar, int i) {
        this.f1877a = i;
        this.f1879c = jVar;
        this.f1878b = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1877a) {
            case 0:
                j jVar = this.f1879c;
                int iK0 = ((LinearLayoutManager) jVar.f1891d0.getLayoutManager()).K0() - 1;
                if (iK0 >= 0) {
                    Calendar calendarA = v.a(this.f1878b.f1936c.f1865a.f1922a);
                    calendarA.add(2, iK0);
                    jVar.L(new n(calendarA));
                }
                break;
            default:
                j jVar2 = this.f1879c;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) jVar2.f1891d0.getLayoutManager();
                View viewM0 = linearLayoutManager.M0(0, linearLayoutManager.v(), false);
                int iH = (viewM0 == null ? -1 : H.H(viewM0)) + 1;
                if (iH < jVar2.f1891d0.getAdapter().a()) {
                    Calendar calendarA2 = v.a(this.f1878b.f1936c.f1865a.f1922a);
                    calendarA2.add(2, iH);
                    jVar2.L(new n(calendarA2));
                }
                break;
        }
    }
}
