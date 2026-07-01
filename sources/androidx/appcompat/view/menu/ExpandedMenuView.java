package androidx.appcompat.view.menu;

import L.C0011l;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import k.InterfaceC0159A;
import k.l;
import k.m;
import k.o;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements l, InterfaceC0159A, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    public static final int[] f1316b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a */
    public m f1317a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0011l c0011lS = C0011l.s(context, attributeSet, f1316b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) c0011lS.f350c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c0011lS.h(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c0011lS.h(1));
        }
        c0011lS.u();
    }

    @Override // k.l
    public final boolean b(o oVar) {
        return this.f1317a.q(oVar, null, 0);
    }

    @Override // k.InterfaceC0159A
    public final void c(m mVar) {
        this.f1317a = mVar;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j2) {
        b((o) getAdapter().getItem(i));
    }
}
