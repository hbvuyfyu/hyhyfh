package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xver.app.R;
import java.util.Calendar;
import n0.AbstractC0297z;
import n0.I;
import n0.W;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC0297z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f1936c;
    public final A0.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1937e;

    public r(ContextThemeWrapper contextThemeWrapper, b bVar, A0.c cVar) {
        n nVar = bVar.f1865a;
        n nVar2 = bVar.d;
        if (nVar.f1922a.compareTo(nVar2.f1922a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (nVar2.f1922a.compareTo(bVar.f1866b.f1922a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f1937e = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * o.d) + (l.Q(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f1936c = bVar;
        this.d = cVar;
        if (this.f3461a.a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.f3462b = true;
    }

    @Override // n0.AbstractC0297z
    public final int a() {
        return this.f1936c.f1870g;
    }

    @Override // n0.AbstractC0297z
    public final long b(int i) {
        Calendar calendarA = v.a(this.f1936c.f1865a.f1922a);
        calendarA.add(2, i);
        calendarA.set(5, 1);
        Calendar calendarA2 = v.a(calendarA);
        calendarA2.get(2);
        calendarA2.get(1);
        calendarA2.getMaximum(7);
        calendarA2.getActualMaximum(5);
        calendarA2.getTimeInMillis();
        return calendarA2.getTimeInMillis();
    }

    @Override // n0.AbstractC0297z
    public final void c(W w2, int i) {
        q qVar = (q) w2;
        b bVar = this.f1936c;
        Calendar calendarA = v.a(bVar.f1865a.f1922a);
        calendarA.add(2, i);
        n nVar = new n(calendarA);
        qVar.f1934t.setText(nVar.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) qVar.f1935u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !nVar.equals(materialCalendarGridView.a().f1929a)) {
            new o(nVar, bVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // n0.AbstractC0297z
    public final W d(ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!l.Q(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new q(linearLayout, false);
        }
        linearLayout.setLayoutParams(new I(-1, this.f1937e));
        return new q(linearLayout, true);
    }
}
