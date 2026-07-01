package l;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import j.InterfaceC0152b;
import java.util.ArrayList;

/* JADX INFO: renamed from: l.W0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0212W0 implements k.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k.m f3015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k.o f3016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f3017c;

    public C0212W0(Toolbar toolbar) {
        this.f3017c = toolbar;
    }

    @Override // k.y
    public final void b(k.m mVar, boolean z2) {
    }

    @Override // k.y
    public final int c() {
        return 0;
    }

    @Override // k.y
    public final boolean d(k.o oVar) {
        Toolbar toolbar = this.f3017c;
        toolbar.c();
        ViewParent parent = toolbar.h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            toolbar.addView(toolbar.h);
        }
        View actionView = oVar.getActionView();
        toolbar.i = actionView;
        this.f3016b = oVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.i);
            }
            X0 x0H = Toolbar.h();
            x0H.f3018a = (toolbar.f1433n & 112) | 8388611;
            x0H.f3019b = 2;
            toolbar.i.setLayoutParams(x0H);
            toolbar.addView(toolbar.i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((X0) childAt.getLayoutParams()).f3019b != 2 && childAt != toolbar.f1423a) {
                toolbar.removeViewAt(childCount);
                toolbar.f1411E.add(childAt);
            }
        }
        toolbar.requestLayout();
        oVar.f2852C = true;
        oVar.f2863n.p(false);
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof InterfaceC0152b) {
            ((k.q) ((InterfaceC0152b) callback)).f2879a.onActionViewExpanded();
        }
        toolbar.u();
        return true;
    }

    @Override // k.y
    public final boolean f(k.E e2) {
        return false;
    }

    @Override // k.y
    public final boolean h(k.o oVar) {
        Toolbar toolbar = this.f3017c;
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof InterfaceC0152b) {
            ((k.q) ((InterfaceC0152b) callback)).f2879a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.i);
        toolbar.removeView(toolbar.h);
        toolbar.i = null;
        ArrayList arrayList = toolbar.f1411E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f3016b = null;
        toolbar.requestLayout();
        oVar.f2852C = false;
        oVar.f2863n.p(false);
        toolbar.u();
        return true;
    }

    @Override // k.y
    public final void i(Context context, k.m mVar) {
        k.o oVar;
        k.m mVar2 = this.f3015a;
        if (mVar2 != null && (oVar = this.f3016b) != null) {
            mVar2.d(oVar);
        }
        this.f3015a = mVar;
    }

    @Override // k.y
    public final boolean j() {
        return false;
    }

    @Override // k.y
    public final Parcelable k() {
        return null;
    }

    @Override // k.y
    public final void l(boolean z2) {
        if (this.f3016b != null) {
            k.m mVar = this.f3015a;
            if (mVar != null) {
                int size = mVar.f2830f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f3015a.getItem(i) == this.f3016b) {
                        return;
                    }
                }
            }
            h(this.f3016b);
        }
    }

    @Override // k.y
    public final void m(Parcelable parcelable) {
    }
}
