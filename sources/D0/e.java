package D0;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import y.AbstractC0371a;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Z0.i {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f95f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC0371a f96g;

    public /* synthetic */ e(AbstractC0371a abstractC0371a, int i) {
        this.f95f = i;
        this.f96g = abstractC0371a;
    }

    @Override // Z0.i
    public int E(View view) {
        switch (this.f95f) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f96g;
                return sideSheetBehavior.f1966l + sideSheetBehavior.f1969o;
            default:
                return super.E(view);
        }
    }

    @Override // Z0.i
    public int F() {
        switch (this.f95f) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f96g;
                return bottomSheetBehavior.f1775I ? bottomSheetBehavior.f1786T : bottomSheetBehavior.G;
            default:
                return super.F();
        }
    }

    @Override // Z0.i
    public final void W(int i) {
        switch (this.f95f) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f96g;
                    if (bottomSheetBehavior.f1777K) {
                        bottomSheetBehavior.C(1);
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f96g;
                    if (sideSheetBehavior.f1963g) {
                        sideSheetBehavior.r(1);
                    }
                }
                break;
        }
    }

    @Override // Z0.i
    public final void X(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f95f) {
            case 0:
                ((BottomSheetBehavior) this.f96g).u(i2);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f96g;
                WeakReference weakReference = sideSheetBehavior.f1971q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.f1958a.g0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f1975u;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f1958a.k(i);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x005a  */
    @Override // Z0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y(android.view.View r5, float r6, float r7) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.e.Y(android.view.View, float, float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0048  */
    @Override // Z0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l0(android.view.View r4, int r5) {
        /*
            r3 = this;
            int r0 = r3.f95f
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            y.a r3 = r3.f96g
            com.google.android.material.sidesheet.SideSheetBehavior r3 = (com.google.android.material.sidesheet.SideSheetBehavior) r3
            int r5 = r3.h
            r0 = 0
            r1 = 1
            if (r5 != r1) goto L10
            goto L1b
        L10:
            java.lang.ref.WeakReference r3 = r3.f1970p
            if (r3 == 0) goto L1b
            java.lang.Object r3 = r3.get()
            if (r3 != r4) goto L1b
            r0 = r1
        L1b:
            return r0
        L1c:
            y.a r3 = r3.f96g
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r3
            int r0 = r3.f1778L
            r1 = 1
            if (r0 != r1) goto L26
            goto L56
        L26:
            boolean r2 = r3.f1794a0
            if (r2 == 0) goto L2b
            goto L56
        L2b:
            r2 = 3
            if (r0 != r2) goto L48
            int r0 = r3.f1791Y
            if (r0 != r5) goto L48
            java.lang.ref.WeakReference r5 = r3.f1788V
            if (r5 == 0) goto L3d
            java.lang.Object r5 = r5.get()
            android.view.View r5 = (android.view.View) r5
            goto L3e
        L3d:
            r5 = 0
        L3e:
            if (r5 == 0) goto L48
            r0 = -1
            boolean r5 = r5.canScrollVertically(r0)
            if (r5 == 0) goto L48
            goto L56
        L48:
            java.lang.System.currentTimeMillis()
            java.lang.ref.WeakReference r3 = r3.f1787U
            if (r3 == 0) goto L56
            java.lang.Object r3 = r3.get()
            if (r3 != r4) goto L56
            goto L57
        L56:
            r1 = 0
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.e.l0(android.view.View, int):boolean");
    }

    @Override // Z0.i
    public final int m(View view, int i) {
        switch (this.f95f) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f96g;
                return Z0.i.l(i, sideSheetBehavior.f1958a.A(), sideSheetBehavior.f1958a.z());
        }
    }

    @Override // Z0.i
    public final int n(View view, int i) {
        switch (this.f95f) {
            case 0:
                return Z0.i.l(i, ((BottomSheetBehavior) this.f96g).x(), F());
            default:
                return view.getTop();
        }
    }
}
