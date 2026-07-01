package n0;

import L.C0001b;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f3255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3256c;
    public final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M f3259g;
    public final /* synthetic */ RecyclerView h;

    public N(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f3254a = arrayList;
        this.f3255b = null;
        this.f3256c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.f3257e = 2;
        this.f3258f = 2;
    }

    public final void a(W w2, boolean z2) {
        RecyclerView.j(w2);
        RecyclerView recyclerView = this.h;
        Y y2 = recyclerView.f1665j0;
        if (y2 != null) {
            X x2 = y2.f3301e;
            View view = w2.f3285a;
            L.S.h(view, x2 != null ? (C0001b) x2.f3300e.remove(view) : null);
        }
        if (z2 && recyclerView.f1654c0 != null) {
            recyclerView.f1658f.K(w2);
        }
        w2.f3299r = null;
        M mC = c();
        mC.getClass();
        int i = w2.f3289f;
        ArrayList arrayList = mC.a(i).f3249a;
        if (((L) mC.f3252a.get(i)).f3250b <= arrayList.size()) {
            return;
        }
        w2.m();
        arrayList.add(w2);
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        if (i >= 0 && i < recyclerView.f1654c0.b()) {
            return !recyclerView.f1654c0.f3272g ? i : recyclerView.d.e(i, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + recyclerView.f1654c0.b() + recyclerView.y());
    }

    public final M c() {
        if (this.f3259g == null) {
            M m2 = new M();
            m2.f3252a = new SparseArray();
            m2.f3253b = 0;
            this.f3259g = m2;
        }
        return this.f3259g;
    }

    public final void d() {
        ArrayList arrayList = this.f3256c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.f1625s0;
        C0285m c0285m = this.h.b0;
        int[] iArr2 = c0285m.f3407c;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        c0285m.d = 0;
    }

    public final void e(int i) {
        ArrayList arrayList = this.f3256c;
        a((W) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void f(View view) {
        W wI = RecyclerView.I(view);
        boolean zJ = wI.j();
        RecyclerView recyclerView = this.h;
        if (zJ) {
            recyclerView.removeDetachedView(view, false);
        }
        if (wI.i()) {
            wI.f3295n.j(wI);
        } else if (wI.p()) {
            wI.f3291j &= -33;
        }
        g(wI);
        if (recyclerView.f1634H == null || wI.g()) {
            return;
        }
        recyclerView.f1634H.d(wI);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(n0.W r12) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.N.g(n0.W):void");
    }

    public final void h(View view) {
        D d;
        W wI = RecyclerView.I(view);
        boolean z2 = (wI.f3291j & 12) != 0;
        RecyclerView recyclerView = this.h;
        if (!z2 && wI.k() && (d = recyclerView.f1634H) != null) {
            C0281i c0281i = (C0281i) d;
            if (wI.c().isEmpty() && c0281i.f3365g && !wI.f()) {
                if (this.f3255b == null) {
                    this.f3255b = new ArrayList();
                }
                wI.f3295n = this;
                wI.f3296o = true;
                this.f3255b.add(wI);
                return;
            }
        }
        if (wI.f() && !wI.h() && !recyclerView.f1666k.f3462b) {
            throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.y());
        }
        wI.f3295n = this;
        wI.f3296o = false;
        this.f3254a.add(wI);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0533 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final n0.W i(int r27, long r28) {
        /*
            Method dump skipped, instruction units count: 1388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.N.i(int, long):n0.W");
    }

    public final void j(W w2) {
        if (w2.f3296o) {
            this.f3255b.remove(w2);
        } else {
            this.f3254a.remove(w2);
        }
        w2.f3295n = null;
        w2.f3296o = false;
        w2.f3291j &= -33;
    }

    public final void k() {
        H h = this.h.f1668l;
        this.f3258f = this.f3257e + (h != null ? h.f3240j : 0);
        ArrayList arrayList = this.f3256c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f3258f; size--) {
            e(size);
        }
    }
}
