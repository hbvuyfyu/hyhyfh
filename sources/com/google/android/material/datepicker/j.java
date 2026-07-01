package com.google.android.material.datepicker;

import L.S;
import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import n0.C0295x;
import n0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class j<S> extends s {

    /* JADX INFO: renamed from: X */
    public int f1886X;

    /* JADX INFO: renamed from: Y */
    public b f1887Y;

    /* JADX INFO: renamed from: Z */
    public n f1888Z;

    /* JADX INFO: renamed from: a0 */
    public int f1889a0;
    public c b0;

    /* JADX INFO: renamed from: c0 */
    public RecyclerView f1890c0;

    /* JADX INFO: renamed from: d0 */
    public RecyclerView f1891d0;

    /* JADX INFO: renamed from: e0 */
    public View f1892e0;

    /* JADX INFO: renamed from: f0 */
    public View f1893f0;

    /* JADX INFO: renamed from: g0 */
    public View f1894g0;

    /* JADX INFO: renamed from: h0 */
    public View f1895h0;

    public final void L(n nVar) {
        r rVar = (r) this.f1891d0.getAdapter();
        int iD = rVar.f1936c.f1865a.d(nVar);
        int iD2 = iD - rVar.f1936c.f1865a.d(this.f1888Z);
        boolean z2 = Math.abs(iD2) > 3;
        boolean z3 = iD2 > 0;
        this.f1888Z = nVar;
        if (z2 && z3) {
            this.f1891d0.Y(iD - 3);
            this.f1891d0.post(new I.a(this, iD, 3));
        } else if (!z2) {
            this.f1891d0.post(new I.a(this, iD, 3));
        } else {
            this.f1891d0.Y(iD + 3);
            this.f1891d0.post(new I.a(this, iD, 3));
        }
    }

    public final void M(int i) {
        this.f1889a0 = i;
        if (i == 2) {
            this.f1890c0.getLayoutManager().n0(this.f1888Z.f1924c - ((x) this.f1890c0.getAdapter()).f1941c.f1887Y.f1865a.f1924c);
            this.f1894g0.setVisibility(0);
            this.f1895h0.setVisibility(8);
            this.f1892e0.setVisibility(8);
            this.f1893f0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.f1894g0.setVisibility(8);
            this.f1895h0.setVisibility(0);
            this.f1892e0.setVisibility(0);
            this.f1893f0.setVisibility(0);
            L(this.f1888Z);
        }
    }

    @Override // Y.AbstractComponentCallbacksC0051x
    public final void t(Bundle bundle) {
        super.t(bundle);
        if (bundle == null) {
            bundle = this.f1174f;
        }
        this.f1886X = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f1887Y = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f1888Z = (n) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // Y.AbstractComponentCallbacksC0051x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        int i2;
        C0295x c0295x;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(h(), this.f1886X);
        this.b0 = new c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        n nVar = this.f1887Y.f1865a;
        if (l.Q(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = com.xver.app.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = com.xver.app.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        Resources resources = H().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.xver.app.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.xver.app.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.xver.app.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.xver.app.R.dimen.mtrl_calendar_days_of_week_height);
        int i3 = o.d;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.xver.app.R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(com.xver.app.R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(com.xver.app.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.xver.app.R.id.mtrl_calendar_days_of_week);
        S.h(gridView, new R.h(1));
        int i4 = this.f1887Y.f1868e;
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new e(i4) : new e()));
        gridView.setNumColumns(nVar.d);
        gridView.setEnabled(false);
        this.f1891d0 = (RecyclerView) viewInflate.findViewById(com.xver.app.R.id.mtrl_calendar_months);
        this.f1891d0.setLayoutManager(new g(this, i2, i2));
        this.f1891d0.setTag("MONTHS_VIEW_GROUP_TAG");
        r rVar = new r(contextThemeWrapper, this.f1887Y, new A0.c(18, this));
        this.f1891d0.setAdapter(rVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.xver.app.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(com.xver.app.R.id.mtrl_calendar_year_selector_frame);
        this.f1890c0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f1890c0.setLayoutManager(new GridLayoutManager(integer));
            this.f1890c0.setAdapter(new x(this));
            this.f1890c0.g(new h(this));
        }
        if (viewInflate.findViewById(com.xver.app.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.xver.app.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            S.h(materialButton, new E0.e(3, this));
            View viewFindViewById = viewInflate.findViewById(com.xver.app.R.id.month_navigation_previous);
            this.f1892e0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.xver.app.R.id.month_navigation_next);
            this.f1893f0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f1894g0 = viewInflate.findViewById(com.xver.app.R.id.mtrl_calendar_year_selector_frame);
            this.f1895h0 = viewInflate.findViewById(com.xver.app.R.id.mtrl_calendar_day_selector_frame);
            M(1);
            materialButton.setText(this.f1888Z.c());
            this.f1891d0.h(new i(this, rVar, materialButton));
            materialButton.setOnClickListener(new O0.e(1, this));
            this.f1893f0.setOnClickListener(new f(this, rVar, 1));
            this.f1892e0.setOnClickListener(new f(this, rVar, 0));
        }
        if (!l.Q(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (c0295x = new C0295x()).f3457a) != (recyclerView = this.f1891d0)) {
            Z z2 = c0295x.f3458b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f1657e0;
                if (arrayList != null) {
                    arrayList.remove(z2);
                }
                c0295x.f3457a.setOnFlingListener(null);
            }
            c0295x.f3457a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                c0295x.f3457a.h(z2);
                c0295x.f3457a.setOnFlingListener(c0295x);
                new Scroller(c0295x.f3457a.getContext(), new DecelerateInterpolator());
                c0295x.f();
            }
        }
        this.f1891d0.Y(rVar.f1936c.f1865a.d(this.f1888Z));
        S.h(this.f1891d0, new R.h(2));
        return viewInflate;
    }

    @Override // Y.AbstractComponentCallbacksC0051x
    public final void z(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f1886X);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f1887Y);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f1888Z);
    }
}
